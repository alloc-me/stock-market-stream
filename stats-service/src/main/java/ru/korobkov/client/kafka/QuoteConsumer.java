package ru.korobkov.client.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.korobkov.client.infrastructure.ProcessedQuoteRepository;
import ru.korobkov.client.models.dto.QuoteEvent;
import ru.korobkov.client.services.ProcessedQuoteService;
import ru.korobkov.client.services.TickerStatsService;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class QuoteConsumer {
    private final ObjectMapper objectMapper;
    private final ProcessedQuoteService processedQuoteService;
    private final TickerStatsService tickerStatsService;

    @KafkaListener(topics = KafkaTopics.TICKERS, groupId = "${spring.kafka.consumer.group-id}")
    @Transactional
    public void onQuote(String json) {
        QuoteEvent event;
        try {
            event = objectMapper.readValue(json, QuoteEvent.class);
        } catch (JacksonException e) {
            throw new RuntimeException("Failed to deserialize QuoteEvent", e);
        }

        if (processedQuoteService.isProcessed(event)) return;

        tickerStatsService.update(event);
        processedQuoteService.markAsProcessed(event);
    }
}
