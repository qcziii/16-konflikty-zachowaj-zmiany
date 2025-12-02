package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 09, kursant: Piórnik w ofercie")
class Cw09KursantTest extends ApiTest {

    @Test
    @DisplayName("Produkt 5 to Piórnik za 24.90 zł")
    void pencilCaseIsProductFive() throws Exception {
        getJson("/api/products/5")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Piórnik"))
                .andExpect(jsonPath("$.price").value(24.90));
    }

    @Test
    @DisplayName("Zamówienie 2 piórników: 49.80 zł")
    void ordersPencilCases() throws Exception {
        postJson("/api/orders", "{\"productId\":5,\"quantity\":2}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.total").value(49.80));
    }
}
