package ru.korobkov.server.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SoftDelete;
import ru.korobkov.server.models.primitives.Money;

@Entity
@Table(name = "tickers")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@SoftDelete(columnName = "is_deleted")
public class Ticker extends BaseEntity{
    @Column(unique = true, nullable = false)
    private String name;

    @Embedded
    @AttributeOverride(
            name = "amount",
            column = @Column(name = "price", precision = 19, scale = 4, nullable = false)
    )
    private Money price;
}
