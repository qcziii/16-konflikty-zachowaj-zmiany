package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 11, egzaminator: lista złych pól w błędzie 400")
class Cw11EgzaminatorBledyTest extends ApiTest {

    @Test
    @DisplayName("Zła ilość i zły e-mail: 400 z errors.quantity i errors.customerEmail")
    void listsInvalidFields() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":0,\"customerEmail\":\"nie-email\"}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.quantity").exists())
                .andExpect(jsonPath("$.errors.customerEmail").exists())
                .andExpect(jsonPath("$.errors.productId").doesNotExist());
    }
}
