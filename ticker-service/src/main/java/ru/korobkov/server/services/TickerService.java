package ru.korobkov.server.services;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.korobkov.server.infrastructure.TickerRepository;
import ru.korobkov.server.kafka.KafkaTopics;
import ru.korobkov.server.models.Ticker;
import ru.korobkov.server.models.dto.QuoteEvent;
import ru.korobkov.server.models.primitives.Money;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class TickerService {
    private final TickerRepository tickerRepository;
    private final OutboxService outboxService;

    @Transactional
    public Ticker addTicker(String name, BigDecimal price) {
        Money money = new Money(price);
        Ticker ticker = tickerRepository.save(new Ticker(name, money));

        outboxService.save(KafkaTopics.TICKERS, QuoteEvent.valueOf(ticker));

        return ticker;
    }

    @Transactional
    public Ticker updateTicker(UUID id, String name, BigDecimal price) {
        Ticker ticker = tickerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ticker with id " + id + " not found!"));

        ticker.setName(name);
        ticker.setPrice(new Money(price));

        outboxService.save(KafkaTopics.TICKERS, QuoteEvent.valueOf(ticker));

        return ticker;
    }

    @Transactional
    public void delete(UUID id){
        tickerRepository.deleteById(id);
    }

    public Ticker getTicker(UUID id) {
        return tickerRepository.findById(id)
                .orElseThrow(() ->  new IllegalArgumentException("ticker with id " + id + " not found!"));
    }

    public List<Ticker> getAllTickers() {
        return tickerRepository.findAll();
    }

    @Scheduled(fixedDelay = 2000)
    void quoteGeneration() {
        Optional<Ticker> optionalTicker = tickerRepository.findRandom();

        if(optionalTicker.isEmpty()) return;

        Ticker ticker = optionalTicker.get();

        BigDecimal price = ticker.getPrice().getAmount();
        double changePercent = new Random().nextDouble(-0.01, 0.01);
        BigDecimal change = price.multiply(BigDecimal.valueOf(changePercent));
        price = price.add(change);

        ticker.setPrice(new Money(price));

        outboxService.save(KafkaTopics.TICKERS, QuoteEvent.valueOf(ticker));
    }
}
