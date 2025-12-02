package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 02, egzaminator: wyszukiwanie produktów")
class Cw02EgzaminatorTest extends ApiTest {

    @Test
    @DisplayName("GET /api/products/search?name=A zwraca produkty z literą 'a' w nazwie (bez względu na wielkość liter)")
    void searchesByName() throws Exception {
        getJson("/api/products/search?name=A")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].name", contains("Lampka", "Plecak")));
    }
}
