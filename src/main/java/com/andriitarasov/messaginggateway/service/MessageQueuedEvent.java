package com.andriitarasov.messaginggateway.service;

import java.util.UUID;

public record MessageQueuedEvent(UUID messageId) {
}
