package com.andriitarasov.messaginggateway.service.provider;

import com.andriitarasov.messaginggateway.domain.Channel;
import com.andriitarasov.messaginggateway.domain.Message;

import java.util.UUID;

public class MockChannelProvider implements ChannelProvider {
    private final Channel channel;

    public MockChannelProvider(Channel channel) {
        this.channel = channel;
    }

    @Override
    public Channel channel() {
        return channel;
    }

    @Override
    public ProviderResult send(Message message) {
        return ProviderResult.accepted(channel.name().toLowerCase() + "-" + UUID.randomUUID());
    }
}
