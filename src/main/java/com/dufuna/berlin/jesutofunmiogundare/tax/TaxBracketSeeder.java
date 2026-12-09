package com.dufuna.berlin.jesutofunmiogundare.tax;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

// Runs once when the app starts and stores the brackets in the H2 database.
// @Order(1) makes it run before the example calculation (which is @Order(2)).
@Component
@Order(1)
public class TaxBracketSeeder implements CommandLineRunner {

    private final TaxBracketRepository repository;

    // Constructor injection again: Spring passes in the repository.
    public TaxBracketSeeder(TaxBracketRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        // Only seed an empty table, so brackets are never stored twice.
        if (repository.count() == 0) {
            repository.saveAll(australianResidentBrackets());
        }
    }

    // Australian resident rates. Each lower bound is the amount the rate starts
    // ABOVE: "$18,201 to $37,000 at 19%" means 19c for each $1 over $18,200.
    public static List<TaxBracket> australianResidentBrackets() {
        return List.of(
                bracket("0", "18200", "0"),
                bracket("18200", "37000", "0.19"),
                bracket("37000", "90000", "0.325"),
                bracket("90000", "180000", "0.37"),
                bracket("180000", null, "0.45"));
    }

    // Strings keep BigDecimal exact (new BigDecimal(0.325) would not be).
    private static TaxBracket bracket(String lower, String upper, String rate) {
        return new TaxBracket(
                new BigDecimal(lower),
                upper == null ? null : new BigDecimal(upper),
                new BigDecimal(rate));
    }
}
