package ru.korobkov.client.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.korobkov.client.infrastructure.TickerStatRepository;
import ru.korobkov.client.models.TickerStat;
import ru.korobkov.client.models.dto.QuoteEvent;
import ru.korobkov.client.models.primitives.Money;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class TickerStatsService {
    private final TickerStatRepository tickerStatRepository;

    public void update(QuoteEvent event) {
        Optional<TickerStat> tickerStat = tickerStatRepository.findByTickerId(event.tickerId());

        tickerStat.ifPresentOrElse(
                stats -> {
                    BigDecimal maxPrice = event.price().max(stats.getMaxPrice().getAmount());
                    BigDecimal minPrice = event.price().min(stats.getMinPrice().getAmount());
                    BigDecimal totalPrice = stats.getAvgPrice().getAmount()
                            .multiply(BigDecimal.valueOf(stats.getCount()))
                            .add(event.price());
                    BigDecimal avgPrice = totalPrice
                            .divide(BigDecimal.valueOf(stats.getCount() + 1), 4, RoundingMode.HALF_UP);

                    stats.setMaxPrice(new Money(maxPrice));
                    stats.setMinPrice(new Money(minPrice));
                    stats.setAvgPrice(new Money(avgPrice));
                },

                () -> {
                    TickerStat newStat = new TickerStat(
                            event.tickerId(),
                            event.tickerName(),
                            new Money(event.price())
                    );

                    tickerStatRepository.save(newStat);
                }
        );
    }

    public List<TickerStat> getAll() {
        return tickerStatRepository.findAll();
    }

    public TickerStat get(UUID id) {
        return tickerStatRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found ticker with id " + id));
    }
}
