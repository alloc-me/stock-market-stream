package ru.korobkov.client.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.korobkov.client.models.ProcessedQuote;

import java.time.Instant;
import java.util.UUID;

public interface ProcessedQuoteRepository extends JpaRepository<ProcessedQuote, UUID> {
    boolean existsByTickerIdAndTimestamp(UUID tickerId, Instant timestamp);
}
