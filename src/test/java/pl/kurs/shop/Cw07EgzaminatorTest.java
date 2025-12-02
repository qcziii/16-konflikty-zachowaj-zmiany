package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 07, egzaminator: e-mail klienta")
class Cw07EgzaminatorTest extends ApiTest {

    @Test
    @DisplayName("Zamówienie bez e-maila albo ze złym e-mailem: 400")
    void emailIsRequired() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":1}").andExpect(status().isBadRequest());
        postJson("/api/orders", "{\"productId\":4,\"quantity\":1,\"customerEmail\":\"nie-email\"}")
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("E-mail jest zapisany i zwracany w odpowiedzi")
    void emailIsStored() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":1,\"customerEmail\":\"ola@example.com\"}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerEmail").value("ola@example.com"));
    }
}
