package ru.korobkov.server.presentation;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.korobkov.server.models.Ticker;
import ru.korobkov.server.models.dto.TickerRequest;
import ru.korobkov.server.services.TickerService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tickers")
@RequiredArgsConstructor
public class TickerController {
    private final TickerService tickerService;

    @PostMapping
    public Ticker create(@RequestBody TickerRequest request) {
        return tickerService.addTicker(request.name(), request.price());
    }

    @PutMapping("/{id}")
    public Ticker update(@PathVariable UUID id,
                         @RequestBody TickerRequest request) {
        return tickerService.updateTicker(id, request.name(), request.price());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        tickerService.delete(id);
    }

    @GetMapping("/{id}")
    public Ticker get(@PathVariable UUID id) {
        return tickerService.getTicker(id);
    }

    @GetMapping
    public List<Ticker> getAll() {
        return tickerService.getAllTickers();
    }

}
