package com.dufuna.berlin.jesutofunmiogundare.tax;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Makes the tax calculator available over HTTP.
 */
// @RestController: Spring sends web requests to this class and writes
// whatever its methods return straight into the response as JSON.
@RestController
public class TaxController {

    private final TaxCalculatorService taxCalculatorService;

    /**
     * Creates the controller.
     *
     * @param taxCalculatorService the service that does the calculation
     */
    public TaxController(TaxCalculatorService taxCalculatorService) {
        this.taxCalculatorService = taxCalculatorService;
    }

    /**
     * Returns the tax owed on an income, e.g. GET /api/tax?income=50000.
     *
     * @param income the yearly income, zero or more
     * @return the income and the tax owed
     */
    // @RequestParam takes "income" from the URL and converts it to a BigDecimal.
    @GetMapping("/api/tax")
    public TaxResponse getTax(@RequestParam BigDecimal income) {
        return new TaxResponse(income, taxCalculatorService.calculateTax(income));
    }

    // The service rejects a negative income with this exception: the caller's
    // mistake, so answer 400 Bad Request instead of 500 Server Error.
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Map<String, String> handleInvalidIncome(IllegalArgumentException exception) {
        return Map.of("error", exception.getMessage());
    }

    // No income in the URL at all, or an empty one (?income=).
    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Map<String, String> handleMissingIncome() {
        return Map.of("error", "Income is required, e.g. /api/tax?income=50000");
    }

    // An income that is not a number, e.g. ?income=abc.
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Map<String, String> handleNonNumericIncome() {
        return Map.of("error", "Income must be a number, e.g. /api/tax?income=50000");
    }
}
