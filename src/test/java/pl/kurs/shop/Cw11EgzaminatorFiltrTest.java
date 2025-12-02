package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Ćw. 11, egzaminator: filtrowanie po statusie")
class Cw11EgzaminatorFiltrTest extends ApiTest {

    @Test
    @DisplayName("GET /api/orders?status=PAID zwraca tylko opłacone")
    void filtersByStatus() throws Exception {
        long paid = placeOrder(1, 1);
        long fresh = placeOrder(1, 1);
        patchUrl("/api/orders/" + paid + "/status?status=PAID").andExpect(status().isOk());
        getJson("/api/orders?status=PAID")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", hasItem((int) paid)))
                .andExpect(jsonPath("$[*].id", not(hasItem((int) fresh))));
    }
}
