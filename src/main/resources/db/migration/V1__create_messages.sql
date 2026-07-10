CREATE TABLE messages (
    id UUID PRIMARY KEY,
    recipient VARCHAR(255) NOT NULL,
    content VARCHAR(4000) NOT NULL,
    requested_channel VARCHAR(32),
    channel VARCHAR(32),
    status VARCHAR(32) NOT NULL,
    attempts INTEGER NOT NULL DEFAULT 0,
    provider_message_id VARCHAR(255),
    failure_reason VARCHAR(1000),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL,
    version BIGINT NOT NULL DEFAULT 0
);

CREATE INDEX idx_messages_channel_status ON messages (channel, status);
CREATE INDEX idx_messages_created_at ON messages (created_at);
