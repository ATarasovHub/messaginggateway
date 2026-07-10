package com.andriitarasov.messaginggateway.api;

import com.andriitarasov.messaginggateway.api.dto.MessageResponse;
import com.andriitarasov.messaginggateway.api.dto.WebhookRequest;
import com.andriitarasov.messaginggateway.config.GatewayProperties;
import com.andriitarasov.messaginggateway.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/webhooks/messages")
@RequiredArgsConstructor
public class WebhookController {
    private final MessageService service;
    private final GatewayProperties properties;

    @PostMapping("/{id}/status")
    public MessageResponse updateStatus(@PathVariable UUID id,
                                        @RequestHeader("X-Webhook-Secret") String secret,
                                        @Valid @RequestBody WebhookRequest request) {
        if (!properties.webhookSecret().equals(secret)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid webhook secret");
        }
        return service.updateStatus(id, request);
    }
}
