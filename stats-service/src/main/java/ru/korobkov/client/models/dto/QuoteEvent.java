package ru.korobkov.client.models.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record QuoteEvent(
        UUID tickerId,
        String tickerName,
        BigDecimal price,
        Instant timestamp
) {}