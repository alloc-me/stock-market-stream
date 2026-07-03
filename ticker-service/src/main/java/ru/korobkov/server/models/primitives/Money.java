package ru.korobkov.server.models.primitives;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Money {
    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    public Money(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("amount can't be null");
        }
        if(amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("money can't be less than zero!");
        }

        this.amount = amount;
    }

    public String toString() {
        return amount.toPlainString();
    }
}
