package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 07, kursant: powtórzenie zamówienia")
class Cw07KursantTest extends ApiTest {

    @Test
    @DisplayName("POST /api/orders/{id}/repeat tworzy nowe zamówienie z tym samym produktem i ilością")
    void repeatsOrder() throws Exception {
        long id = placeOrder(4, 3);
        postJson("/api/orders/" + id + "/repeat", "")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(not((int) id)))
                .andExpect(jsonPath("$.productId").value(4))
                .andExpect(jsonPath("$.quantity").value(3))
                .andExpect(jsonPath("$.status").value("NEW"));
        getJson("/api/products/4").andExpect(jsonPath("$.stock").value(294));
    }

    @Test
    @DisplayName("Powtórzenie nieistniejącego zamówienia: 404")
    void repeatMissingOrder() throws Exception {
        postJson("/api/orders/999999/repeat", "").andExpect(status().isNotFound());
    }
}
