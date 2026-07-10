package com.andriitarasov.messaginggateway.api.dto;

import com.andriitarasov.messaginggateway.domain.MessageStatus;
import jakarta.validation.constraints.NotNull;

public record WebhookRequest(@NotNull MessageStatus status, String providerMessageId, String failureReason) {
}
