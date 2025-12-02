package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 01, egzaminator: anulowanie zamówienia")
class Cw01EgzaminatorTest extends ApiTest {

    @Test
    @DisplayName("Nowe zamówienie można anulować (NEW -> CANCELLED)")
    void cancelsNewOrder() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=CANCELLED")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));
    }

    @Test
    @DisplayName("Opłaconego zamówienia nie można anulować (409)")
    void cannotCancelPaidOrder() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=PAID").andExpect(status().isOk());
        patchUrl("/api/orders/" + id + "/status?status=CANCELLED").andExpect(status().isConflict());
    }

    @Test
    @DisplayName("Anulowane zamówienie jest ostateczne (CANCELLED -> PAID: 409)")
    void cancelledIsFinal() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=CANCELLED").andExpect(status().isOk());
        patchUrl("/api/orders/" + id + "/status?status=PAID").andExpect(status().isConflict());
    }
}
