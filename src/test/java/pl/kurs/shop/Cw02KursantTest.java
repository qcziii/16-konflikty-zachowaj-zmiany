package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 02, kursant: dostępne produkty")
class Cw02KursantTest extends ApiTest {

    @Test
    @DisplayName("GET /api/products/available zwraca tylko produkty ze stanem > 0")
    void listsAvailableProducts() throws Exception {
        getJson("/api/products/available")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].name", contains("Kubek", "Plecak", "Zeszyt")));
    }
}
