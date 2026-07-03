package ru.korobkov.server.models.dto;

import ru.korobkov.server.models.Ticker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record QuoteEvent(
        UUID tickerId,
        String tickerName,
        BigDecimal price,
        Instant timestamp
) {
    public static QuoteEvent valueOf(Ticker ticker) {
        return new QuoteEvent(
                ticker.getId(),
                ticker.getName(),
                ticker.getPrice().getAmount(),
                ticker.getUpdatedAt()
        );
    }
}