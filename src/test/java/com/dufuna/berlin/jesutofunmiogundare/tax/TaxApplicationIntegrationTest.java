package com.dufuna.berlin.jesutofunmiogundare.tax;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Starts the real Spring app with the H2 database, to check the pieces work
// together: the seeder stored the brackets and the service reads them back.
@SpringBootTest
class TaxApplicationIntegrationTest {

    // In tests, Spring injects beans into fields marked @Autowired.
    @Autowired
    private TaxBracketRepository repository;

    @Autowired
    private TaxCalculatorService service;

    @Test
    void bracketsArePersistedAtStartup() {
        assertEquals(5, repository.count());
    }

    @Test
    void serviceCalculatesUsingPersistedBrackets() {
        assertEquals(new BigDecimal("63097.00"), service.calculateTax(new BigDecimal("200000")));
    }
}
