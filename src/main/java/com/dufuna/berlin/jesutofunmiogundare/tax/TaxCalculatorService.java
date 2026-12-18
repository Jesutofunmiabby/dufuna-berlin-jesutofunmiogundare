package com.dufuna.berlin.jesutofunmiogundare.tax;

import java.math.BigDecimal;

/**
 * Works out how much tax is owed on an income.
 */
public interface TaxCalculatorService {

    /**
     * Calculates the tax owed on the given income.
     *
     * @param income the yearly income, zero or more
     * @return the tax owed, rounded to the cent
     * @throws IllegalArgumentException if the income is null or negative
     * @throws IllegalStateException if no tax brackets are configured
     */
    BigDecimal calculateTax(BigDecimal income);
}
