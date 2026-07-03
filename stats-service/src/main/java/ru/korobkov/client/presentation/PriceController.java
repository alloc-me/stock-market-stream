package ru.korobkov.client.presentation;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.korobkov.client.services.PriceService;

import java.math.BigDecimal;

@RequestMapping("/price")
@RestController
@RequiredArgsConstructor
public class PriceController {
    private final PriceService priceService;

    @GetMapping("/{tickerName}")
    public BigDecimal getActualPrice(@PathVariable String tickerName) {
        return priceService.getCurrentPrice(tickerName);
    }
}
