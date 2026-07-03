--liquibase formatted sql
--changeset korobkov:1

CREATE TABLE outbox (
    id UUID PRIMARY KEY,
    topic VARCHAR NOT NULL,
    payload VARCHAR NOT NULL,
    published BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE tickers (
    id UUID PRIMARY KEY,
    name VARCHAR NOT NULL UNIQUE,
    price DECIMAL(19, 4) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    is_deleted BOOLEAN DEFAULT FALSE
);