# Unified Messaging Gateway

A channel-agnostic messaging API built with Java 25 and Spring Boot 4.1. It accepts one message contract and routes delivery through SMS, WhatsApp, Telegram, Email, RCS, or Viber.

## Business flow

- `POST /messages` queues a message and returns `202 Accepted`.
- If no channel is requested, the cheapest enabled channel is tried first.
- Explicit WhatsApp delivery falls back through `WHATSAPP → SMS → EMAIL`.
- Provider processing is asynchronous after the database transaction commits.
- Messages move through `QUEUED`, `SENT`, `DELIVERED`, and `FAILED`.
- Failed messages can be queued again through `POST /messages/{id}/retry`.
- Provider callbacks update delivery state through a secret-protected webhook.
- A per-recipient rolling one-minute limit protects the gateway from bursts.
- Statistics are grouped by actual channel and delivery status.

All providers currently use deterministic mock adapters at the integration boundary, so real provider SDKs can replace them independently.

## API

The OpenAPI 3.1 contract is available at [`/openapi.yaml`](http://localhost:8080/openapi.yaml).

Example request:

```bash
curl -X POST http://localhost:8080/messages \
  -H "Content-Type: application/json" \
  -d '{"recipient":"+49123456789","content":"Your order is ready","channel":"WHATSAPP"}'
```

## Local environment

```bash
docker compose up --build
```

PostgreSQL stores messages and Flyway owns the schema. Redis is provisioned for distributed gateway integrations, while the current per-instance rate limiter uses Caffeine for low-latency counters.

Important environment variables include `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`, `REDIS_HOST`, `WEBHOOK_SECRET`, `RATE_LIMIT_PER_MINUTE`, and individual channel flags such as `WHATSAPP_ENABLED`.
