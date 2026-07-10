package com.andriitarasov.messaginggateway.api.dto;

import com.andriitarasov.messaginggateway.domain.Channel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SendMessageRequest(
        @NotBlank @Size(max = 255) String recipient,
        @NotBlank @Size(max = 4000) String content,
        Channel channel
) {
}
