package com.dufuna.berlin.jesutofunmiogundare.service;

import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;

import java.util.List;

// What the rest of the app can ask for; the storage details stay hidden behind it.
public interface LekkiPropertyService {

    // Save a property and return the saved property.
    LekkiProperty saveProperty(LekkiProperty property);

    // Get one property by its id; returns null if there is no match.
    LekkiProperty getProperty(String propertyId);

    // Get all saved properties.
    List<LekkiProperty> getProperties();

    // Replace an existing property and return the stored version.
    LekkiProperty updateProperty(LekkiProperty property);
}
