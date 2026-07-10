package com.andriitarasov.messaginggateway.api.dto;

import com.andriitarasov.messaginggateway.domain.Channel;
import com.andriitarasov.messaginggateway.domain.Message;
import com.andriitarasov.messaginggateway.domain.MessageStatus;

import java.time.Instant;
import java.util.UUID;

public record MessageResponse(
        UUID id,
        String recipient,
        String content,
        Channel requestedChannel,
        Channel channel,
        MessageStatus status,
        int attempts,
        String providerMessageId,
        String failureReason,
        Instant createdAt,
        Instant updatedAt
) {
    public static MessageResponse from(Message message) {
        return new MessageResponse(message.getId(), message.getRecipient(), message.getContent(),
                message.getRequestedChannel(), message.getChannel(), message.getStatus(), message.getAttempts(),
                message.getProviderMessageId(), message.getFailureReason(), message.getCreatedAt(), message.getUpdatedAt());
    }
}
