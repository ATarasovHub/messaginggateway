package com.andriitarasov.messaginggateway.service.provider;

public record ProviderResult(boolean accepted, String providerMessageId, String error) {
    public static ProviderResult accepted(String id) {
        return new ProviderResult(true, id, null);
    }
}
