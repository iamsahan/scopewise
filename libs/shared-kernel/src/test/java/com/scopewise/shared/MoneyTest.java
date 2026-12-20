package com.scopewise.shared;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class MoneyTest {
    
    @Test
    void roundsToTwoDecimals() {
        Money money = new Money("19.999");
        assertThat(money.toString()).isEqualTo("20.00");
    }

    @Test
    void addsAndMultiplies() {
        Money unitPrice = new Money("19.99");
        Money total = unitPrice.times(3).add(new Money("11.99"));
        assertThat(total.toString()).isEqualTo("71.96");
    }
}
