package com.andriitarasov.messaginggateway.api;

import com.andriitarasov.messaginggateway.api.dto.MessageResponse;
import com.andriitarasov.messaginggateway.api.dto.SendMessageRequest;
import com.andriitarasov.messaginggateway.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService service;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public MessageResponse send(@Valid @RequestBody SendMessageRequest request) {
        return service.send(request);
    }

    @GetMapping("/{id}")
    public MessageResponse get(@PathVariable UUID id) {
        return service.get(id);
    }

    @PostMapping("/{id}/retry")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public MessageResponse retry(@PathVariable UUID id) {
        return service.retry(id);
    }
}
