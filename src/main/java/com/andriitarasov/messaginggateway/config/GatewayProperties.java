package com.andriitarasov.messaginggateway.config;

import com.andriitarasov.messaginggateway.domain.Channel;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

@ConfigurationProperties(prefix = "gateway")
public record GatewayProperties(
        String webhookSecret,
        int rateLimitPerMinute,
        int maxAttempts,
        Map<Channel, ChannelSettings> channels
) {
    public GatewayProperties {
        channels = channels == null ? new EnumMap<>(Channel.class) : new EnumMap<>(channels);
    }

    public record ChannelSettings(boolean enabled, BigDecimal price) {
    }
}
