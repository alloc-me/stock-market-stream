package ru.korobkov.server.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.korobkov.server.models.OutboxMessage;

import java.util.List;
import java.util.UUID;

public interface OutboxRepository extends JpaRepository<OutboxMessage, UUID> {
    List<OutboxMessage> findByPublishedFalse();
}