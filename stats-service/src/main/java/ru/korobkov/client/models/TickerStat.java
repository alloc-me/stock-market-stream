package ru.korobkov.client.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SoftDelete;
import ru.korobkov.client.models.primitives.Money;

import java.util.UUID;

@Entity
@Table(name = "ticker_stats")
@SoftDelete(columnName = "is_deleted")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Getter
@Setter
public class TickerStat extends BaseEntity{
    public TickerStat(UUID tickerId, String tickerName, Money price) {
        this.tickerId = tickerId;
        this.tickerName = tickerName;
        this.maxPrice = this.minPrice = this.avgPrice = price;
        this.count = 1;
    }

    @Column(nullable = false, unique = true)
    private UUID tickerId;

    @Column(nullable = false, unique = true)
    private String tickerName;

    @Embedded
    @AttributeOverride(
            name = "amount",
            column = @Column(name = "avg_price", precision = 19, scale = 4, nullable = false)
    )
    private Money avgPrice;

    @Embedded
    @AttributeOverride(
            name = "amount",
            column = @Column(name = "max_price", precision = 19, scale = 4, nullable = false)
    )
    private Money maxPrice;

    @Embedded
    @AttributeOverride(
            name = "amount",
            column = @Column(name = "min_price", precision = 19, scale = 4, nullable = false)
    )
    private Money minPrice;

    @Column(nullable = false)
    private int count;
}
