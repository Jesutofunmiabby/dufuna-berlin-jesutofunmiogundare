package com.dufuna.berlin.jesutofunmiogundare.tax;

import java.math.BigDecimal;

/**
 * The answer sent back by the tax endpoint. Spring turns it into JSON,
 * e.g. {"income":50000,"tax":7797.00}.
 *
 * @param income the income that was asked about
 * @param tax the tax owed on that income
 */
public record TaxResponse(BigDecimal income, BigDecimal tax) {
}
