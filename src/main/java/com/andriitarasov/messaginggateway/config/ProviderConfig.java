package com.andriitarasov.messaginggateway.config;

import com.andriitarasov.messaginggateway.domain.Channel;
import com.andriitarasov.messaginggateway.service.provider.ChannelProvider;
import com.andriitarasov.messaginggateway.service.provider.MockChannelProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class ProviderConfig {
    @Bean
    List<ChannelProvider> channelProviders() {
        return Arrays.stream(Channel.values()).map(MockChannelProvider::new).map(ChannelProvider.class::cast).toList();
    }
}
