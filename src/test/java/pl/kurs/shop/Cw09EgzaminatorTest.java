package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 09, egzaminator: Długopis w ofercie")
class Cw09EgzaminatorTest extends ApiTest {

    @Test
    @DisplayName("Na liście produktów jest Długopis za 2.50 zł, 500 sztuk")
    void penIsInOffer() throws Exception {
        getJson("/api/products")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.name == 'Długopis')].price", hasItem(2.50)))
                .andExpect(jsonPath("$[?(@.name == 'Długopis')].stock", hasItem(500)));
    }
}
