package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 05, egzaminator: limit sztuk z konfiguracji")
class Cw05EgzaminatorTest extends ApiTest {

    @Autowired
    ShopProperties shopProperties;

    @Test
    @DisplayName("shop.max-quantity-per-order = 20 jest wczytane z application.yml")
    void limitIsConfigured() {
        assertThat(shopProperties.maxQuantityPerOrder()).isEqualTo(20);
    }

    @Test
    @DisplayName("21 sztuk: 409 i komunikat o limicie; 20 sztuk przechodzi")
    void rejectsMoreThanLimit() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":21}")
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail", containsString("Maksymalnie 20")));
        postJson("/api/orders", "{\"productId\":4,\"quantity\":20}").andExpect(status().isCreated());
    }
}
