package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.endsWith;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 08, egzaminator: etykiety cen ze stanem magazynu")
class Cw08EgzaminatorTest extends ApiTest {

    @Test
    @DisplayName("Mało sztuk (Plecak: 5): etykieta kończy się na \"(ostatnie sztuki)\"")
    void lowStockLabel() throws Exception {
        getJson("/api/products/2")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceLabel", endsWith(" zł (ostatnie sztuki)")));
    }

    @Test
    @DisplayName("Brak towaru (Lampka: 0): etykieta kończy się na \"(niedostępny)\"")
    void outOfStockLabel() throws Exception {
        getJson("/api/products/3").andExpect(jsonPath("$.priceLabel", endsWith(" zł (niedostępny)")));
    }

    @Test
    @DisplayName("Dużo sztuk (Kubek: 100): sama cena, bez dopisku")
    void normalLabel() throws Exception {
        getJson("/api/products/1").andExpect(jsonPath("$.priceLabel", endsWith("99 zł")));
    }
}
