package com.dufuna.berlin.jesutofunmiogundare.tax;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Spring Data JPA creates the implementation of this interface at runtime.
// JpaRepository<TaxBracket, Long> already gives save, findAll, count, deleteById, ...
public interface TaxBracketRepository extends JpaRepository<TaxBracket, Long> {

    // Spring reads the method name and builds the query:
    // "select all brackets, ordered by lowerBound, lowest first".
    List<TaxBracket> findAllByOrderByLowerBoundAsc();
}
