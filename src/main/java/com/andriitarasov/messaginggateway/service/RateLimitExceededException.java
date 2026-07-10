package com.andriitarasov.messaginggateway.service;

public class RateLimitExceededException extends RuntimeException {
    public RateLimitExceededException(String recipient) {
        super("Rate limit exceeded for recipient: " + recipient);
    }
}
