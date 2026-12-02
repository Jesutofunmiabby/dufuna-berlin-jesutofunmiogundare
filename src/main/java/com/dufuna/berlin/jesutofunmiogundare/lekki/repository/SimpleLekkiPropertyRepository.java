package com.dufuna.berlin.jesutofunmiogundare.lekki.repository;

import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;

import java.util.List;

// The contract for storing properties: it says what can be done, not how.
public interface SimpleLekkiPropertyRepository {

    // Store a property, using its id as the key.
    void save(LekkiProperty property);

    // Find one property by its id; returns null if there is no match.
    LekkiProperty findById(String propertyId);

    // Return every saved property, or an empty list if there are none.
    List<LekkiProperty> findAll();

    // Replace the existing record that has the same id.
    void update(LekkiProperty property);
}
