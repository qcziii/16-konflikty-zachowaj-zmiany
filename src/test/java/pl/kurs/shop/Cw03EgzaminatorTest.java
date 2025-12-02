package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 03, egzaminator: stan magazynu")
class Cw03EgzaminatorTest extends ApiTest {

    @Test
    @DisplayName("Zamówienie większe niż stan magazynu (Plecak: 5 szt., zamawiamy 6): 409 i komunikat")
    void rejectsMoreThanInStock() throws Exception {
        postJson("/api/orders", "{\"productId\":2,\"quantity\":6}")
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail", containsString("dostępne 5")));
        getJson("/api/products/2").andExpect(jsonPath("$.stock").value(5));
    }

    @Test
    @DisplayName("Produkt niedostępny (Lampka: 0 szt.): 409")
    void rejectsOutOfStock() throws Exception {
        postJson("/api/orders", "{\"productId\":3,\"quantity\":1}").andExpect(status().isConflict());
    }

    @Test
    @DisplayName("Cały stan magazynu (5 z 5) można zamówić")
    void allowsWholeStock() throws Exception {
        postJson("/api/orders", "{\"productId\":2,\"quantity\":5}").andExpect(status().isCreated());
    }
}
