package ru.korobkov.server.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.korobkov.server.models.Ticker;

import java.util.Optional;
import java.util.UUID;

public interface TickerRepository extends JpaRepository<Ticker, UUID> {
    @Query(value = "SELECT * FROM tickers WHERE is_deleted = false ORDER BY random() LIMIT 1", nativeQuery = true)
    Optional<Ticker> findRandom();

    Optional<Ticker> findByName(String name);
}
