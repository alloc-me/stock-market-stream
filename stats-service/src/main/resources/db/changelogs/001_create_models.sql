--liquibase formatted sql
--changeset korobkov:1

CREATE TABLE ticker_stats (
    id UUID PRIMARY KEY,
    ticker_id UUID NOT NULL UNIQUE,
    ticker_name VARCHAR(255) NOT NULL UNIQUE,
    avg_price NUMERIC(19, 4) NOT NULL,
    max_price NUMERIC(19, 4) NOT NULL,
    min_price NUMERIC(19, 4) NOT NULL,
    count INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    is_deleted BOOLEAN DEFAULT FALSE
);

CREATE TABLE processed_quotes (
    id UUID PRIMARY KEY,
    ticker_id UUID NOT NULL,
    timestamp TIMESTAMP NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
