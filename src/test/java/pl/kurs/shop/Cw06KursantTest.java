package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 06, kursant: rabat 10% od 20 sztuk")
class Cw06KursantTest extends ApiTest {

    @Test
    @DisplayName("25 zeszytów po 4.20: 105.00 - 10% = 94.50")
    void bigOrderGetsTenPercent() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":25}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.total").value(94.50));
    }

    @Test
    @DisplayName("15 zeszytów: nadal 5% (63.00 - 5% = 59.85)")
    void mediumOrderStillGetsFivePercent() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":15}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.total").value(59.85));
    }
}
