package ru.korobkov.client.services;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import ru.korobkov.server.grps.PriceRequest;
import ru.korobkov.server.grps.PriceResponse;
import ru.korobkov.server.grps.PriceServiceGrpc;

import java.math.BigDecimal;

@Service
public class PriceService {

    @GrpcClient("ticker-service")
    private PriceServiceGrpc.PriceServiceBlockingStub priceServiceStub;

    public BigDecimal getCurrentPrice(String tickerName) {
        PriceRequest request = PriceRequest.newBuilder()
                .setTickerName(tickerName)
                .build();

        PriceResponse response = priceServiceStub.getCurrentPrice(request);
        return new BigDecimal(response.getPrice());
    }
}
