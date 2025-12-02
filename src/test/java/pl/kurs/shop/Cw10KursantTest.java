package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 10, kursant: zamówienia produktu")
class Cw10KursantTest extends ApiTest {

    @Test
    @DisplayName("GET /api/orders/by-product/4 zwraca tylko zamówienia zeszytów")
    void listsOrdersOfProduct() throws Exception {
        long a = placeOrder(4, 1);
        placeOrder(1, 1);
        long b = placeOrder(4, 2);
        getJson("/api/orders/by-product/4")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", contains((int) a, (int) b)));
    }
}
