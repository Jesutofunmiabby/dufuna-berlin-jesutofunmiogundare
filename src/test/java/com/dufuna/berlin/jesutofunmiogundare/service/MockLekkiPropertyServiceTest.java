package com.dufuna.berlin.jesutofunmiogundare.service;

import com.dufuna.berlin.jesutofunmiogundare.lekki.repository.SimpleLekkiPropertyRepositoryImpl;
import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MockLekkiPropertyServiceTest {

    private MockLekkiPropertyService service;

    // A fresh repository is passed in through the constructor for every test,
    // so tests never see each other's data.
    @BeforeEach
    void setUp() {
        service = new MockLekkiPropertyService(new SimpleLekkiPropertyRepositoryImpl());
    }

    private LekkiProperty property(String id, String type) {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(id);
        property.setType(type);
        return property;
    }

    @Test
    void savePropertyReturnsTheSavedProperty() {
        LekkiProperty duplex = property("LK-001", "Duplex");

        LekkiProperty saved = service.saveProperty(duplex);

        assertSame(duplex, saved);
        assertSame(duplex, service.getProperty("LK-001")); // and it was really stored
    }

    @Test
    void getPropertyByIdReturnsTheMatchingProperty() {
        service.saveProperty(property("LK-001", "Duplex"));
        service.saveProperty(property("LK-002", "Bungalow"));

        assertEquals("Bungalow", service.getProperty("LK-002").getType());
    }

    @Test
    void getPropertiesReturnsAllSavedProperties() {
        service.saveProperty(property("LK-001", "Duplex"));
        service.saveProperty(property("LK-002", "Bungalow"));

        List<LekkiProperty> all = service.getProperties();

        assertEquals(2, all.size());
        assertTrue(all.contains(property("LK-001", null)));
        assertTrue(all.contains(property("LK-002", null)));
    }

    @Test
    void getPropertyWithMissingIdReturnsNull() {
        service.saveProperty(property("LK-001", "Duplex"));

        assertNull(service.getProperty("LK-999"));
    }

    @Test
    void updatePropertyReturnsTheNewVersion() {
        service.saveProperty(property("LK-002", "Bungalow"));

        LekkiProperty updated = service.updateProperty(property("LK-002", "Terrace"));

        assertEquals("Terrace", updated.getType());
    }

    @Test
    void savePropertyWithNullIdThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.saveProperty(property(null, "Duplex")));
    }

    @Test
    void updatePropertyWithMissingIdThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateProperty(property("LK-999", "Duplex")));
    }
}
