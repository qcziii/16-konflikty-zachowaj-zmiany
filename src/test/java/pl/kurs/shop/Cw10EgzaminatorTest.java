package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.hasItems;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 10, egzaminator: lista zamówień i anulowanie")
class Cw10EgzaminatorTest extends ApiTest {

    @Test
    @DisplayName("GET /api/orders zwraca złożone zamówienia")
    void listsOrders() throws Exception {
        long a = placeOrder(1, 1);
        long b = placeOrder(4, 2);
        getJson("/api/orders")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", hasItems((int) a, (int) b)));
    }
}
