package ru.korobkov.client.presentation;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.korobkov.client.models.TickerStat;
import ru.korobkov.client.services.TickerStatsService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/ticker-stat")
@RequiredArgsConstructor
public class TickerStatController {
    private final TickerStatsService tickerStatsService;

    @GetMapping
    public List<TickerStat> getAll() {
        return tickerStatsService.getAll();
    }

    @GetMapping("/{id}")
    public TickerStat get(@PathVariable UUID id) {
        return tickerStatsService.get(id);
    }
}
