package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 05, kursant: minimalna wartość zamówienia z konfiguracji")
class Cw05KursantTest extends ApiTest {

    @Autowired
    ShopProperties shopProperties;

    @Test
    @DisplayName("shop.min-order-value = 10.00 jest wczytane z application.yml")
    void minimumIsConfigured() {
        assertThat(shopProperties.minOrderValue()).isEqualByComparingTo(new BigDecimal("10.00"));
    }

    @Test
    @DisplayName("Zamówienie za 8.40 zł (2 zeszyty): 409 i komunikat; za 12.60 zł przechodzi")
    void rejectsTooSmallOrder() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":2}")
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail", containsString("Minimalna wartość zamówienia")));
        postJson("/api/orders", "{\"productId\":4,\"quantity\":3}").andExpect(status().isCreated());
    }
}
