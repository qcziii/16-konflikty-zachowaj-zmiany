package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 03, kursant: limit sztuk w zamówieniu")
class Cw03KursantTest extends ApiTest {

    @Test
    @DisplayName("51 sztuk (Zeszyt, w magazynie 300): 409 i komunikat o limicie")
    void rejectsMoreThanLimit() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":51}")
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail", containsString("Maksymalnie 50")));
    }

    @Test
    @DisplayName("Dokładnie 50 sztuk przechodzi")
    void allowsLimit() throws Exception {
        postJson("/api/orders", "{\"productId\":4,\"quantity\":50}").andExpect(status().isCreated());
    }

    @Test
    @DisplayName("Ponad limit i ponad stan (Kubek: 100 szt., zamawiamy 120): komunikat o limicie")
    void limitIsCheckedFirst() throws Exception {
        postJson("/api/orders", "{\"productId\":1,\"quantity\":120}")
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail", containsString("Maksymalnie 50")));
    }
}
