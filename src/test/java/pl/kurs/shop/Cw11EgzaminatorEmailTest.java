package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 11, egzaminator: e-mail klienta")
class Cw11EgzaminatorEmailTest extends ApiTest {

    @Test
    @DisplayName("Zamówienie bez e-maila: 400; z e-mailem: e-mail w odpowiedzi")
    void emailIsRequiredAndStored() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":1}").andExpect(status().isBadRequest());
        postJson("/api/orders", "{\"productId\":4,\"quantity\":1,\"customerEmail\":\"ola@example.com\"}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerEmail").value("ola@example.com"));
    }
}
