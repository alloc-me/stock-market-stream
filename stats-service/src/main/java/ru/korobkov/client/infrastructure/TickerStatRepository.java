package ru.korobkov.client.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.korobkov.client.models.TickerStat;

import java.util.Optional;
import java.util.UUID;

public interface TickerStatRepository extends JpaRepository<TickerStat, UUID> {
    Optional<TickerStat> findByTickerId(UUID tickerId);
}
