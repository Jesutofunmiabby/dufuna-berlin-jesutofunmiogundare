package com.dufuna.berlin.jesutofunmiogundare.tax;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.math.BigDecimal;

/**
 * One tax bracket: a range of income and the rate that applies to it.
 */
// @Entity: JPA stores each TaxBracket object as one row in a TAX_BRACKET table.
@Entity
public class TaxBracket {

    // @Id is the primary key; @GeneratedValue lets the database number the rows.
    @Id
    @GeneratedValue
    private Long id;

    // The rate applies only to income ABOVE this amount (e.g. 18200 means "over $18,200").
    // Without precision/scale, JPA would store BigDecimal with just 2 decimal places.
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal lowerBound;

    // Income up to and including this amount; null means "no upper limit" (top bracket).
    @Column(precision = 15, scale = 2)
    private BigDecimal upperBound;

    // Stored as a fraction: 0.325 means 32.5%. Scale 4 keeps 0.325 exact.
    @Column(nullable = false, precision = 5, scale = 4)
    private BigDecimal rate;

    // JPA needs a no-argument constructor to build objects from database rows.
    protected TaxBracket() {
    }

    /**
     * Creates a bracket.
     *
     * @param lowerBound the rate applies to income above this amount
     * @param upperBound the last amount in the bracket, or null for no upper limit
     * @param rate the tax rate as a fraction, e.g. 0.19 for 19%
     */
    public TaxBracket(BigDecimal lowerBound, BigDecimal upperBound, BigDecimal rate) {
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.rate = rate;
    }

    /** Returns the database id, or null if the bracket is not saved yet. */
    public Long getId() {
        return id;
    }

    /** Returns the amount above which the rate applies. */
    public BigDecimal getLowerBound() {
        return lowerBound;
    }

    /** Returns the last amount in the bracket, or null for no upper limit. */
    public BigDecimal getUpperBound() {
        return upperBound;
    }

    /** Returns the tax rate as a fraction. */
    public BigDecimal getRate() {
        return rate;
    }

    /** Returns a readable description of the bracket. */
    @Override
    public String toString() {
        return "TaxBracket{over " + lowerBound
                + " up to " + (upperBound == null ? "no limit" : upperBound)
                + " at " + rate + "}";
    }
}
