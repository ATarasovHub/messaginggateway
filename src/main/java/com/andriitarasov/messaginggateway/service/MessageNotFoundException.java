package com.andriitarasov.messaginggateway.service;

import java.util.UUID;

public class MessageNotFoundException extends RuntimeException {
    public MessageNotFoundException(UUID id) {
        super("Message not found: " + id);
    }
}
