package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 11, kursant: zła wartość parametru")
class Cw11KursantParametrTest extends ApiTest {

    @Test
    @DisplayName("PATCH ...?status=WYSLANE: 400 z komunikatem o parametrze status")
    void wrongStatusValue() throws Exception {
        long id = placeOrder(1, 1);
        patchUrl("/api/orders/" + id + "/status?status=WYSLANE")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail", containsString("parametru status: WYSLANE")));
    }
}
