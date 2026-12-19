package dev.debugkit.checkout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;

import static dev.debugkit.checkout.PaymentGateway.TestCard.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CheckoutTest {
    @Autowired MockMvc http;
    @Autowired ObjectMapper json;
    @Autowired OrderRepository orders;
    @MockitoSpyBean PaymentGateway payments;

    @BeforeEach
    void clearOrders() {
        orders.deleteAll();
    }

    @Test
    void approvedOrderIsVisibleInHistory() throws Exception {
        long id = approve();
        verify(payments).authorize(id, APPROVE);
        http.perform(get("/orders/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.item").value("Mug"));
        assertThat(orders.count()).isOne();
    }

    @Test
    void declinedOrderMustNotAppearInHistory() throws Exception {
        long previous = approve();
        long rejected = decline();
        verify(payments).authorize(rejected, DECLINE);
        assertThat(rejected).isNotEqualTo(previous);
        http.perform(get("/orders/{id}", previous))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.item").value("Mug"));
        http.perform(get("/orders/{id}", rejected))
                .andExpect(status().isNotFound());
        assertThat(orders.existsById(rejected)).isFalse();
        assertThat(orders.count()).isOne();
    }

    @Test
    void blankItemNeverReachesPayment() throws Exception {
        http.perform(post("/checkout").contentType(APPLICATION_JSON)
                .content("""
                    {"item":"  ","testCard":"APPROVE"}
                    """))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(payments);
        assertThat(orders.count()).isZero();
    }

    @Test
    void unknownOrderReturnsNotFound() throws Exception {
        http.perform(get("/orders/999999"))
                .andExpect(status().isNotFound());
    }

    private long approve() throws Exception {
        var response = http.perform(post("/checkout").contentType(APPLICATION_JSON)
                .content("""
                    {"item":"Mug","testCard":"APPROVE"}
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andReturn().getResponse();
        return json.readTree(response.getContentAsString()).get("id").asLong();
    }

    private long decline() throws Exception {
        var response = http.perform(post("/checkout").contentType(APPLICATION_JSON)
                .content("""
                    {"item":"Notebook","testCard":"DECLINE"}
                    """))
                .andExpect(status().isPaymentRequired())
                .andExpect(jsonPath("$.error").value("Payment declined"))
                .andExpect(jsonPath("$.orderId").isNumber())
                .andReturn().getResponse();
        return json.readTree(response.getContentAsString()).get("orderId").asLong();
    }
}
