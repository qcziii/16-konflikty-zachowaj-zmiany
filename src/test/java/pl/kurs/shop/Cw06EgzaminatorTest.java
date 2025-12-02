package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import pl.kurs.shop.order.PriceCalculator;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 06, egzaminator: PriceCalculator i zaokrąglanie")
class Cw06EgzaminatorTest extends ApiTest {

    @Autowired
    PriceCalculator priceCalculator;

    @Test
    @DisplayName("PriceCalculator: 3 x 4.20 = 12.60, wynik ma 2 miejsca po przecinku")
    void calculatorRoundsToGrosze() {
        BigDecimal total = priceCalculator.total(new BigDecimal("4.20"), 3);
        assertThat(total).isEqualTo(new BigDecimal("12.60"));
        assertThat(total.scale()).isEqualTo(2);
    }

    @Test
    @DisplayName("API: 10 kubków po 19.99 z rabatem 5% = 189.91 (zaokrąglone, nie 189.905)")
    void orderTotalIsRounded() throws Exception {
        postJson("/api/orders", "{\"productId\":1,\"quantity\":10}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.total").value(189.91));
    }
}
