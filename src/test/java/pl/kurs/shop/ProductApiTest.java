package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.hasItems;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Produkty (to działało przed rozgałęzieniem)")
class ProductApiTest extends ApiTest {

    @Test
    @DisplayName("Lista produktów zawiera produkty startowe")
    void listsProducts() throws Exception {
        getJson("/api/products")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].name", hasItems("Kubek", "Plecak", "Lampka", "Zeszyt")));
    }

    @Test
    @DisplayName("Produkt po id; nieistniejący daje 404")
    void getsProductById() throws Exception {
        getJson("/api/products/1")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Kubek"));
        getJson("/api/products/999").andExpect(status().isNotFound());
    }
}
