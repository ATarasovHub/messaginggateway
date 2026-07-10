package com.andriitarasov.messaginggateway.service.provider;

import com.andriitarasov.messaginggateway.domain.Channel;
import com.andriitarasov.messaginggateway.domain.Message;

public interface ChannelProvider {
    Channel channel();

    ProviderResult send(Message message);
}
