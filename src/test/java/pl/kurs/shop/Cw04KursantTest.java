package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 04, kursant: dostępność produktu")
class Cw04KursantTest extends ApiTest {

    @Test
    @DisplayName("available = true, gdy stan > 0 (Kubek), false, gdy stan = 0 (Lampka)")
    void productHasAvailability() throws Exception {
        getJson("/api/products/1")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.available").value(true));
        getJson("/api/products/3").andExpect(jsonPath("$.available").value(false));
    }

    @Test
    @DisplayName("Zamówienie całego stanu zmienia available na false")
    void availabilityFollowsStock() throws Exception {
        postJson("/api/orders", "{\"productId\":2,\"quantity\":5}").andExpect(status().isCreated());
        getJson("/api/products/2").andExpect(jsonPath("$.available").value(false));
    }
}
