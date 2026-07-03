package ru.korobkov.client.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.korobkov.client.infrastructure.ProcessedQuoteRepository;
import ru.korobkov.client.models.ProcessedQuote;
import ru.korobkov.client.models.dto.QuoteEvent;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProcessedQuoteService {
    private final ProcessedQuoteRepository processedQuoteRepository;
    public boolean isProcessed(QuoteEvent event) {
        return processedQuoteRepository.existsByTickerIdAndTimestamp(event.tickerId(), event.timestamp());
    }

    @Transactional
    public void markAsProcessed(QuoteEvent event) {
        ProcessedQuote processedQuote = new ProcessedQuote(event.tickerId(), event.timestamp());

        processedQuoteRepository.save(processedQuote);
    }
}
