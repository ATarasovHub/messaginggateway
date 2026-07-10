package com.andriitarasov.messaginggateway.service;

import com.andriitarasov.messaginggateway.config.GatewayProperties;
import com.andriitarasov.messaginggateway.domain.Channel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ChannelRouter {
    private static final List<Channel> WHATSAPP_FALLBACK = List.of(Channel.WHATSAPP, Channel.SMS, Channel.EMAIL);
    private final GatewayProperties properties;

    public List<Channel> route(Channel requestedChannel) {
        if (requestedChannel == Channel.WHATSAPP) {
            return WHATSAPP_FALLBACK.stream().filter(this::isAvailable).toList();
        }
        if (requestedChannel != null) {
            return isAvailable(requestedChannel) ? List.of(requestedChannel) : List.of();
        }
        return Arrays.stream(Channel.values())
                .filter(this::isAvailable)
                .sorted(Comparator.comparing(channel -> properties.channels().get(channel).price()))
                .toList();
    }

    private boolean isAvailable(Channel channel) {
        var settings = properties.channels().get(channel);
        return settings != null && settings.enabled();
    }
}
