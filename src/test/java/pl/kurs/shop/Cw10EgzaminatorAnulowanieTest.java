package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 10, egzaminator: anulowanie")
class Cw10EgzaminatorAnulowanieTest extends ApiTest {

    @Test
    @DisplayName("NEW -> CANCELLED dozwolone, PAID -> CANCELLED zabronione")
    void cancelsOnlyNewOrders() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=CANCELLED")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));
        long paid = placeOrder(1, 1);
        patchUrl("/api/orders/" + paid + "/status?status=PAID").andExpect(status().isOk());
        patchUrl("/api/orders/" + paid + "/status?status=CANCELLED").andExpect(status().isConflict());
    }
}
