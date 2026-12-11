package com.dufuna.berlin.jesutofunmiogundare.lekki;

import com.dufuna.berlin.jesutofunmiogundare.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.jesutofunmiogundare.lekki.repository.SimpleLekkiPropertyRepositoryImpl;
import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;
import com.dufuna.berlin.jesutofunmiogundare.service.LekkiPropertyService;
import com.dufuna.berlin.jesutofunmiogundare.service.MockLekkiPropertyService;

import java.time.LocalDate;

public class MockLekkiPropertyApp {

    public static void main(String[] args) {
        // Create the repository here and pass it in through the service's constructor.
        SimpleLekkiPropertyRepository repository = new SimpleLekkiPropertyRepositoryImpl();
        LekkiPropertyService service = new MockLekkiPropertyService(repository);

        // The details that differ between the properties.
        String[] addresses = {
                "12 Admiralty Way, Lekki Phase 1, Lagos",
                "5 Fola Osibo Road, Lekki Phase 1, Lagos",
                "20 Chevron Drive, Lekki, Lagos"
        };
        String[] types = {"Duplex", "Bungalow", "Apartment"};
        int[] bedrooms = {4, 3, 2};

        // Create and save one property on each pass (ids LK-001, LK-002, LK-003).
        System.out.println("--- Saving properties ---");
        for (int i = 0; i < addresses.length; i++) {
            String propertyId = "LK-00" + (i + 1);
            LekkiProperty saved = service.saveProperty(
                    createProperty(propertyId, addresses[i], types[i], bedrooms[i]));
            System.out.println("Saved: " + saved.getPropertyId());
        }

        // Fetch a single property by its id.
        System.out.println("--- Property LK-002 by id ---");
        System.out.println(service.getProperty("LK-002"));

        // Fetch and print every property.
        System.out.println("--- All properties ---");
        for (LekkiProperty property : service.getProperties()) {
            System.out.println(property);
        }

        // Update with a separate object that has the same id, so the stored
        // record is really replaced (changing type and bedrooms).
        System.out.println("--- Updating LK-002 ---");
        System.out.println("Before: " + service.getProperty("LK-002"));
        service.updateProperty(createProperty("LK-002", addresses[1], "Terrace", 5));
        System.out.println("After:  " + service.getProperty("LK-002"));

        // Still the same number of records: replaced, not added.
        System.out.println("Total properties: " + service.getProperties().size());

        // Look up an id that was never saved; getProperty returns null for it.
        System.out.println("--- Looking up LK-999 ---");
        LekkiProperty missing = service.getProperty("LK-999");
        if (missing == null) {
            System.out.println("Property LK-999 not found");
        } else {
            System.out.println(missing);
        }

        // Bad input is rejected: catch the exception so the app keeps running.
        System.out.println("--- Rejecting bad input ---");
        try {
            service.saveProperty(createProperty(null, addresses[0], "Duplex", 4));
        } catch (IllegalArgumentException e) {
            System.out.println("Save rejected: " + e.getMessage());
        }
        try {
            service.updateProperty(createProperty("LK-999", addresses[0], "Duplex", 4));
        } catch (IllegalArgumentException e) {
            System.out.println("Update rejected: " + e.getMessage());
        }
        System.out.println("Total properties: " + service.getProperties().size());
    }

    // Build one property, filling in the details they all share.
    private static LekkiProperty createProperty(String propertyId, String address,
                                                String type, int bedrooms) {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(propertyId);
        property.setAddress(address);
        property.setType(type);
        property.setNumberOfBedrooms(bedrooms);
        property.setNumberOfSittingRooms(2);
        property.setNumberOfKitchens(1);
        property.setNumberOfBathrooms(bedrooms);
        property.setNumberOfToilets(bedrooms + 1);
        property.setOwner("Jesutofunmi Ogundare");
        property.setDescription(type + " with " + bedrooms + " bedrooms");
        property.setValidFrom(LocalDate.of(2026, 1, 1));
        property.setValidTo(LocalDate.of(2026, 12, 31));
        return property;
    }
}
