package com.dufuna.berlin.jesutofunmiogundare.tax;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

// @Service marks this as a Spring bean: Spring creates one instance and manages it.
@Service
public class TaxCalculatorService {

    private final TaxBracketRepository repository;

    // Constructor injection: Spring sees this constructor needs a
    // TaxBracketRepository and passes in the one it created (IoC + DI).
    // With a single constructor, no @Autowired annotation is needed.
    public TaxCalculatorService(TaxBracketRepository repository) {
        this.repository = repository;
    }

    // Progressive tax: the income is cut into slices, one per bracket, and
    // each slice is taxed at its own bracket's rate. The slices are added up.
    public BigDecimal calculateTax(BigDecimal income) {
        if (income == null || income.signum() < 0) {
            throw new IllegalArgumentException("Income must be zero or more, but was " + income);
        }

        // The brackets come from the database, lowest first.
        List<TaxBracket> brackets = repository.findAllByOrderByLowerBoundAsc();

        BigDecimal tax = BigDecimal.ZERO;
        for (TaxBracket bracket : brackets) {
            // Income does not reach this bracket, so it cannot reach any higher one either.
            if (income.compareTo(bracket.getLowerBound()) <= 0) {
                break;
            }
            // The slice ends at the bracket's upper bound, or at the income if that is lower
            // (and the top bracket, with no upper bound, takes the rest of the income).
            BigDecimal sliceTop = bracket.getUpperBound() == null
                    ? income
                    : income.min(bracket.getUpperBound());
            BigDecimal slice = sliceTop.subtract(bracket.getLowerBound());

            tax = tax.add(slice.multiply(bracket.getRate()));
        }
        // Money is shown to the cent.
        return tax.setScale(2, RoundingMode.HALF_UP);
    }
}
