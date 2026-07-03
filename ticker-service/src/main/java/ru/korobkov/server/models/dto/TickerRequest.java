package ru.korobkov.server.models.dto;

import java.math.BigDecimal;

public record TickerRequest(String name, BigDecimal price) {}
