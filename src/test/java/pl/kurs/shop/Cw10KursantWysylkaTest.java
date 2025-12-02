package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 10, kursant: wysyłka")
class Cw10KursantWysylkaTest extends ApiTest {

    @Test
    @DisplayName("PAID -> SHIPPED dozwolone, NEW -> SHIPPED zabronione")
    void shipsOnlyPaidOrders() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=SHIPPED").andExpect(status().isConflict());
        patchUrl("/api/orders/" + id + "/status?status=PAID").andExpect(status().isOk());
        patchUrl("/api/orders/" + id + "/status?status=SHIPPED")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SHIPPED"));
    }
}
