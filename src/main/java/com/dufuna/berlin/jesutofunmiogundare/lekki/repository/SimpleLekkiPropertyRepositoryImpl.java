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
    // Throwing an exception stops the method at once and hands the error back
    // to the caller, so a null property or a null id is never stored.
    @Override
    public void save(LekkiProperty property) {
        if (property == null || property.getPropertyId() == null) {
            throw new IllegalArgumentException("Cannot save: property and its id must not be null");
        }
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

    // Update only replaces a record that already exists. If the id is not in
    // the map, throw so the caller knows nothing was updated.
    @Override
    public void update(LekkiProperty property) {
        if (property == null || !properties.containsKey(property.getPropertyId())) {
            throw new IllegalArgumentException("Cannot update: no property found with id "
                    + (property == null ? "null" : property.getPropertyId()));
        }
        properties.replace(property.getPropertyId(), property);
    }
}
