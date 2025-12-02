package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 04, egzaminator: kategoria produktu")
class Cw04EgzaminatorTest extends ApiTest {

    @Test
    @DisplayName("Produkt w API ma kategorię (Plecak: SPORT, Zeszyt: BIURO)")
    void productHasCategory() throws Exception {
        getJson("/api/products/2")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.category").value("SPORT"));
        getJson("/api/products/4").andExpect(jsonPath("$.category").value("BIURO"));
    }
}
