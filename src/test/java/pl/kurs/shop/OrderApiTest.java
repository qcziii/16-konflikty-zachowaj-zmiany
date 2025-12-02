package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Zamówienia (to działało przed rozgałęzieniem)")
class OrderApiTest extends ApiTest {

    @Test
    @DisplayName("Złożenie zamówienia: 201, suma = cena x ilość, status NEW, stan magazynu maleje")
    void placesOrder() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":3,\"customerEmail\":\"jan@example.com\"}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.total").value(12.60))
                .andExpect(jsonPath("$.status").value("NEW"));
        getJson("/api/products/4").andExpect(jsonPath("$.stock").value(297));
    }

    @Test
    @DisplayName("Od 10 sztuk rabat 5%")
    void bulkDiscount() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":10,\"customerEmail\":\"jan@example.com\"}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.total").value(39.90));
    }

    @Test
    @DisplayName("Niepoprawne zamówienie (ilość 0): 400; nieistniejący produkt: 404")
    void rejectsInvalidOrder() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":0,\"customerEmail\":\"jan@example.com\"}").andExpect(status().isBadRequest());
        postJson("/api/orders", "{\"productId\":999,\"quantity\":1,\"customerEmail\":\"jan@example.com\"}").andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Status: NEW -> PAID dozwolone, PAID -> NEW zabronione (409)")
    void changesStatus() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=PAID")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PAID"));
        patchUrl("/api/orders/" + id + "/status?status=NEW").andExpect(status().isConflict());
    }
}
