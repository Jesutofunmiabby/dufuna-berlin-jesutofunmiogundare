package com.dufuna.berlin.jesutofunmiogundare.lekki;

import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;
import com.dufuna.berlin.jesutofunmiogundare.service.LekkiPropertyService;
import com.dufuna.berlin.jesutofunmiogundare.service.MockLekkiPropertyService;

import java.time.LocalDate;

public class MockLekkiPropertyApp {

    public static void main(String[] args) {
        LekkiPropertyService service = new MockLekkiPropertyService();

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
