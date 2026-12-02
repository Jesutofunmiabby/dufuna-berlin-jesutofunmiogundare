package com.dufuna.berlin.jesutofunmiogundare.service;

import com.dufuna.berlin.jesutofunmiogundare.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.jesutofunmiogundare.lekki.repository.SimpleLekkiPropertyRepositoryImpl;
import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;

import java.util.List;

// Passes each request on to the repository, which does the storing.
public class MockLekkiPropertyService implements LekkiPropertyService {

    // Typed as the interface, so the storage class can be swapped later.
    private final SimpleLekkiPropertyRepository repository = new SimpleLekkiPropertyRepositoryImpl();

    // Save, then return the same property.
    @Override
    public LekkiProperty saveProperty(LekkiProperty property) {
        repository.save(property);
        return property;
    }

    // Look up one property by its id.
    @Override
    public LekkiProperty getProperty(String propertyId) {
        return repository.findById(propertyId);
    }

    // Return everything the repository holds.
    @Override
    public List<LekkiProperty> getProperties() {
        return repository.findAll();
    }

    // Replace the record, then read it back (null if that id was never saved).
    @Override
    public LekkiProperty updateProperty(LekkiProperty property) {
        repository.update(property);
        return repository.findById(property.getPropertyId());
    }
}
