package com.dufuna.berlin.jesutofunmiogundare.tax;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// MockMvc sends pretend HTTP requests to the controller, with no real server.
// Everything behind it is real: the service and the (in-memory) database.
@SpringBootTest
@AutoConfigureMockMvc
class TaxControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsIncomeAndTaxAsJson() throws Exception {
        // 3,572 + 13,000 x 32.5%
        mockMvc.perform(get("/api/tax").param("income", "50000"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.income").value(50000))
                .andExpect(jsonPath("$.tax").value(7797.00));
    }

    @Test
    void firstDollarOverThresholdIsTaxedAt19Cents() throws Exception {
        mockMvc.perform(get("/api/tax").param("income", "18201"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.income").value(18201))
                .andExpect(jsonPath("$.tax").value(0.19));
    }

    @Test
    void negativeIncomeReturns400() throws Exception {
        mockMvc.perform(get("/api/tax").param("income", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Income must be zero or more, but was -1"));
    }

    @Test
    void missingIncomeReturns400() throws Exception {
        mockMvc.perform(get("/api/tax"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Income is required, e.g. /api/tax?income=50000"));
    }

    @Test
    void emptyIncomeReturns400() throws Exception {
        mockMvc.perform(get("/api/tax").param("income", ""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Income is required, e.g. /api/tax?income=50000"));
    }

    @Test
    void nonNumericIncomeReturns400() throws Exception {
        mockMvc.perform(get("/api/tax").param("income", "abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Income must be a number, e.g. /api/tax?income=50000"));
    }
}
