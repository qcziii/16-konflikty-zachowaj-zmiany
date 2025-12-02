package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 11, kursant: anulowanie ze zwrotem na magazyn")
class Cw11KursantAnulowanieTest extends ApiTest {

    @Test
    @DisplayName("Anulowanie nowego zamówienia: status CANCELLED, towar wraca na magazyn")
    void cancelRestocks() throws Exception {
        String body = postJson("/api/orders", "{\"productId\":2,\"quantity\":5}")
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        long id = Long.parseLong(body.replaceAll(".*\"id\":(\\d+).*", "$1"));
        getJson("/api/products/2").andExpect(jsonPath("$.stock").value(0));

        postJson("/api/orders/" + id + "/cancel", "")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));
        getJson("/api/products/2").andExpect(jsonPath("$.stock").value(5));
    }

    @Test
    @DisplayName("Opłaconego zamówienia nie można anulować (409)")
    void cannotCancelPaid() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=PAID").andExpect(status().isOk());
        postJson("/api/orders/" + id + "/cancel", "").andExpect(status().isConflict());
    }
}
