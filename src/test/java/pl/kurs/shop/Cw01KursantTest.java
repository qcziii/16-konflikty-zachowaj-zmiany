package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 01, kursant: wysyłka zamówienia")
class Cw01KursantTest extends ApiTest {

    @Test
    @DisplayName("Opłacone zamówienie można wysłać (PAID -> SHIPPED)")
    void shipsPaidOrder() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=PAID").andExpect(status().isOk());
        patchUrl("/api/orders/" + id + "/status?status=SHIPPED")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SHIPPED"));
    }

    @Test
    @DisplayName("Nieopłaconego zamówienia nie można wysłać (NEW -> SHIPPED: 409)")
    void cannotShipUnpaidOrder() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=SHIPPED").andExpect(status().isConflict());
    }
}
