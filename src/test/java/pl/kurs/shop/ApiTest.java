package pl.kurs.shop;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

/**
 * Base class for API tests. Each test runs in a transaction that is rolled back,
 * so the data from data.sql is the same at the start of every test.
 */
@SpringBootTest
@Transactional
public abstract class ApiTest {

    @Autowired
    WebApplicationContext context;

    protected MockMvc mvc;

    @BeforeEach
    void setUpMockMvc() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    protected ResultActions getJson(String url) throws Exception {
        return mvc.perform(get(url));
    }

    protected ResultActions postJson(String url, String json) throws Exception {
        return mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(json));
    }

    protected ResultActions patchUrl(String url) throws Exception {
        return mvc.perform(patch(url));
    }

    /** Places an order and returns its id. */
    protected long placeOrder(long productId, int quantity) throws Exception {
        String body = postJson("/api/orders", "{\"productId\":" + productId + ",\"quantity\":" + quantity
                + ",\"customerEmail\":\"jan@example.com\"}")
                .andReturn().getResponse().getContentAsString();
        return Long.parseLong(body.replaceAll(".*\"id\":(\\d+).*", "$1"));
    }
}
