package com.dufuna.berlin.jesutofunmiogundare.service;

import com.dufuna.berlin.jesutofunmiogundare.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.jesutofunmiogundare.lekki.repository.SimpleLekkiPropertyRepositoryImpl;
import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;

import java.util.List;

// Passes each request on to the repository, which does the storing.
public class MockLekkiPropertyService implements LekkiPropertyService {

    // Typed as the interface, so the storage class can be swapped later.
    private final SimpleLekkiPropertyRepository repository;

    // The repository is passed in through the constructor instead of being
    // created inside this class. The caller chooses which storage to use, so a
    // test can pass in a fake repository without changing this class.
    public MockLekkiPropertyService(SimpleLekkiPropertyRepository repository) {
        this.repository = repository;
    }

    // Convenience constructor: uses the default in-memory repository.
    public MockLekkiPropertyService() {
        this(new SimpleLekkiPropertyRepositoryImpl());
    }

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

    // Replace the record, then read it back (the repository throws if the id was never saved).
    @Override
    public LekkiProperty updateProperty(LekkiProperty property) {
        repository.update(property);
        return repository.findById(property.getPropertyId());
    }
}
