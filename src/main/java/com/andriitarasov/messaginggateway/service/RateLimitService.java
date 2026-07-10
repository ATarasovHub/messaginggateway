package com.andriitarasov.messaginggateway.service;

import com.andriitarasov.messaginggateway.config.GatewayProperties;
import com.github.benmanes.caffeine.cache.Cache;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class RateLimitService {
    private final Cache<String, AtomicInteger> rateLimitCache;
    private final GatewayProperties properties;

    public void check(String recipient) {
        var counter = rateLimitCache.get(recipient, ignored -> new AtomicInteger());
        if (counter.incrementAndGet() > properties.rateLimitPerMinute()) {
            throw new RateLimitExceededException(recipient);
        }
    }
}
