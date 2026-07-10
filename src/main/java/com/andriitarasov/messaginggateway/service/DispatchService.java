package com.andriitarasov.messaginggateway.service;

import com.andriitarasov.messaginggateway.config.GatewayProperties;
import com.andriitarasov.messaginggateway.domain.MessageStatus;
import com.andriitarasov.messaginggateway.repository.MessageRepository;
import com.andriitarasov.messaginggateway.service.provider.ChannelProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class DispatchService {
    private final MessageRepository repository;
    private final ChannelRouter router;
    private final List<ChannelProvider> providers;
    private final GatewayProperties properties;

    @Transactional
    public void dispatch(UUID id) {
        var message = repository.findById(id).orElseThrow(() -> new MessageNotFoundException(id));
        var providerByChannel = providers.stream().collect(Collectors.toMap(ChannelProvider::channel, Function.identity()));
        var routes = router.route(message.getRequestedChannel());

        for (var channel : routes) {
            if (message.getAttempts() >= properties.maxAttempts()) {
                break;
            }
            message.setChannel(channel);
            message.setAttempts(message.getAttempts() + 1);
            var result = providerByChannel.get(channel).send(message);
            if (result.accepted()) {
                message.setStatus(MessageStatus.SENT);
                message.setProviderMessageId(result.providerMessageId());
                message.setFailureReason(null);
                repository.save(message);
                log.info("Message {} accepted by {} with provider id {}", id, channel, result.providerMessageId());
                return;
            }
            message.setFailureReason(result.error());
        }

        message.setStatus(MessageStatus.FAILED);
        if (routes.isEmpty()) {
            message.setFailureReason("No available channel");
        }
        repository.save(message);
        log.warn("Message {} failed after {} attempts: {}", id, message.getAttempts(), message.getFailureReason());
    }
}
