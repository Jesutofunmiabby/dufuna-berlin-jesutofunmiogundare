package com.dufuna.berlin.jesutofunmiogundare.lekki.repository;

import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Keeps the properties in memory while the program is running.
public class SimpleLekkiPropertyRepositoryImpl implements SimpleLekkiPropertyRepository {

    // A Map suits lookup by id: the id is the key, the property is the value.
    private final Map<String, LekkiProperty> properties = new HashMap<>();

    // put stores the property under its id.
    @Override
    public void save(LekkiProperty property) {
        properties.put(property.getPropertyId(), property);
    }

    // get goes straight to the record with this id (null if it is not there).
    @Override
    public LekkiProperty findById(String propertyId) {
        return properties.get(propertyId);
    }

    // Copy the values into a new list, so callers cannot change the map itself.
    @Override
    public List<LekkiProperty> findAll() {
        return new ArrayList<>(properties.values());
    }

    // replace only swaps a record that already exists; it never adds a new one.
    @Override
    public void update(LekkiProperty property) {
        properties.replace(property.getPropertyId(), property);
    }
}
