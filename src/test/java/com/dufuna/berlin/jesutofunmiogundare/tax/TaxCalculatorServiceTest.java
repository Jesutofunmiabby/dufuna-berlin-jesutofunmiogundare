package com.dufuna.berlin.jesutofunmiogundare.tax;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

// Unit tests of the calculation only: no Spring, no database.
class TaxCalculatorServiceTest {

    private TaxCalculatorService service;

    @BeforeEach
    void setUp() {
        // A Mockito "mock" is a fake repository; we tell it what to return.
        TaxBracketRepository repository = mock(TaxBracketRepository.class);
        when(repository.findAllByOrderByLowerBoundAsc())
                .thenReturn(TaxBracketSeeder.australianResidentBrackets());

        // Constructor injection makes this easy: we pass the fake in ourselves.
        service = new TaxCalculatorServiceImpl(repository);
    }

    // Helper: calculate tax for an income given as text, e.g. "37000".
    private BigDecimal taxFor(String income) {
        return service.calculateTax(new BigDecimal(income));
    }

    @Test
    void incomeAtTaxFreeThresholdPaysNoTax() {
        assertEquals(new BigDecimal("0.00"), taxFor("18200"));
    }

    @Test
    void firstDollarOverThresholdIsTaxedAt19Cents() {
        assertEquals(new BigDecimal("0.19"), taxFor("18201"));
    }

    @Test
    void incomeAtTopOfSecondBracket() {
        // 18,800 x 19%
        assertEquals(new BigDecimal("3572.00"), taxFor("37000"));
    }

    @Test
    void incomeAtTopOfThirdBracket() {
        // 3,572 + 53,000 x 32.5%
        assertEquals(new BigDecimal("20797.00"), taxFor("90000"));
    }

    @Test
    void incomeAtTopOfFourthBracket() {
        // 20,797 + 90,000 x 37%
        assertEquals(new BigDecimal("54097.00"), taxFor("180000"));
    }

    @Test
    void incomeInTopBracket() {
        // 54,097 + 20,000 x 45%
        assertEquals(new BigDecimal("63097.00"), taxFor("200000"));
    }

    @Test
    void zeroIncomePaysNoTax() {
        assertEquals(new BigDecimal("0.00"), taxFor("0"));
    }

    @Test
    void negativeIncomeThrows() {
        assertThrows(IllegalArgumentException.class, () -> taxFor("-1"));
    }

    @Test
    void nullIncomeThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateTax(null));
    }

    @Test
    void emptyBracketsThrows() {
        TaxBracketRepository emptyRepository = mock(TaxBracketRepository.class);
        when(emptyRepository.findAllByOrderByLowerBoundAsc()).thenReturn(List.of());
        TaxCalculatorService unseededService = new TaxCalculatorServiceImpl(emptyRepository);

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> unseededService.calculateTax(new BigDecimal("50000")));
        assertEquals("No tax brackets configured", exception.getMessage());
    }
}
