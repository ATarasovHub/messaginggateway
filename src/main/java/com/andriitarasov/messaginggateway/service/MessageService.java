package com.andriitarasov.messaginggateway.service;

import com.andriitarasov.messaginggateway.api.dto.MessageResponse;
import com.andriitarasov.messaginggateway.api.dto.SendMessageRequest;
import com.andriitarasov.messaginggateway.api.dto.WebhookRequest;
import com.andriitarasov.messaginggateway.config.GatewayProperties;
import com.andriitarasov.messaginggateway.domain.Message;
import com.andriitarasov.messaginggateway.domain.MessageStatus;
import com.andriitarasov.messaginggateway.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.context.ApplicationEventPublisher;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MessageService {
    private final MessageRepository repository;
    private final RateLimitService rateLimitService;
    private final GatewayProperties properties;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public MessageResponse send(SendMessageRequest request) {
        rateLimitService.check(request.recipient());
        var message = Message.builder()
                .id(UUID.randomUUID())
                .recipient(request.recipient())
                .content(request.content())
                .requestedChannel(request.channel())
                .status(MessageStatus.QUEUED)
                .build();
        repository.save(message);
        eventPublisher.publishEvent(new MessageQueuedEvent(message.getId()));
        return MessageResponse.from(message);
    }

    @Transactional(readOnly = true)
    public MessageResponse get(UUID id) {
        return MessageResponse.from(find(id));
    }

    @Transactional
    public MessageResponse retry(UUID id) {
        var message = find(id);
        if (message.getStatus() != MessageStatus.FAILED) {
            throw new IllegalStateException("Only FAILED messages can be retried");
        }
        if (message.getAttempts() >= properties.maxAttempts()) {
            message.setAttempts(0);
        }
        message.setStatus(MessageStatus.QUEUED);
        message.setFailureReason(null);
        repository.save(message);
        eventPublisher.publishEvent(new MessageQueuedEvent(id));
        return MessageResponse.from(message);
    }

    @Transactional
    public MessageResponse updateStatus(UUID id, WebhookRequest request) {
        if (request.status() == MessageStatus.QUEUED) {
            throw new IllegalArgumentException("Webhook cannot move a message to QUEUED");
        }
        var message = find(id);
        message.setStatus(request.status());
        if (request.providerMessageId() != null) {
            message.setProviderMessageId(request.providerMessageId());
        }
        message.setFailureReason(request.failureReason());
        return MessageResponse.from(repository.save(message));
    }

    private Message find(UUID id) {
        return repository.findById(id).orElseThrow(() -> new MessageNotFoundException(id));
    }
}
