package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 08, kursant: cena z przecinkiem")
class Cw08KursantTest extends ApiTest {

    @Test
    @DisplayName("Etykieta ceny ma przecinek: Kubek \"19,99 zł\", Plecak \"149,00 zł...\"")
    void priceLabelUsesComma() throws Exception {
        getJson("/api/products/1")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceLabel", startsWith("19,99 zł")));
        getJson("/api/products/2").andExpect(jsonPath("$.priceLabel", startsWith("149,00 zł")));
    }
}
