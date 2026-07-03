package ru.korobkov.server.services;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import ru.korobkov.producer.grps.PriceRequest;
import ru.korobkov.producer.grps.PriceResponse;
import ru.korobkov.producer.grps.PriceServiceGrpc;
import ru.korobkov.server.infrastructure.TickerRepository;
import ru.korobkov.server.models.Ticker;

@GrpcService
@RequiredArgsConstructor
public class PriceService extends PriceServiceGrpc.PriceServiceImplBase {
    private final TickerRepository tickerRepository;

    @Override
    public void getCurrentPrice(PriceRequest request, StreamObserver<PriceResponse> responseObserver) {
        Ticker ticker = tickerRepository.findByName(request.getTickerName())
                .orElseThrow(() -> new IllegalArgumentException("not found ticker with name " + request.getTickerName()));

        PriceResponse response = PriceResponse.newBuilder()
                .setTickerName(ticker.getName())
                .setPrice(ticker.getPrice().toString())
                .setTimestamp(ticker.getUpdatedAt().toString())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
