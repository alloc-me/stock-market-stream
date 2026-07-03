package ru.korobkov.server.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "outbox")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Getter
public class OutboxMessage extends BaseEntity {
    @Column(nullable = false)
    private String topic;

    @Column(nullable = false)
    private String payload;

    @Setter
    private boolean published;
}
