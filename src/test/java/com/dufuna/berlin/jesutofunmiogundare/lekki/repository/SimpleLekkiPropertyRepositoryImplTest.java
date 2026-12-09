package com.dufuna.berlin.jesutofunmiogundare.lekki.repository;

import com.dufuna.berlin.jesutofunmiogundare.model.LekkiProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimpleLekkiPropertyRepositoryImplTest {

    private SimpleLekkiPropertyRepositoryImpl repository;

    // Runs before every test, so each test starts with an empty repository.
    @BeforeEach
    void setUp() {
        repository = new SimpleLekkiPropertyRepositoryImpl();
    }

    // Small helper: a property with just the fields these tests care about.
    private LekkiProperty property(String id, String type) {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(id);
        property.setType(type);
        return property;
    }

    @Test
    void saveThenFindByIdReturnsTheSavedProperty() {
        LekkiProperty duplex = property("LK-001", "Duplex");

        repository.save(duplex);

        // assertSame: it is the very same object we stored.
        assertSame(duplex, repository.findById("LK-001"));
    }

    @Test
    void findByIdReturnsNullForUnknownId() {
        assertNull(repository.findById("LK-999"));
    }

    @Test
    void findAllReturnsEverySavedProperty() {
        repository.save(property("LK-001", "Duplex"));
        repository.save(property("LK-002", "Bungalow"));
        repository.save(property("LK-003", "Apartment"));

        List<LekkiProperty> all = repository.findAll();

        assertEquals(3, all.size());
        // LekkiProperty.equals compares ids, so contains() matches by id.
        assertTrue(all.contains(property("LK-002", null)));
    }

    @Test
    void findAllReturnsEmptyListWhenNothingSaved() {
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void updateReplacesTheExistingRecord() {
        repository.save(property("LK-002", "Bungalow"));

        // A separate object with the same id but a different type.
        repository.update(property("LK-002", "Terrace"));

        assertEquals("Terrace", repository.findById("LK-002").getType());
        assertEquals(1, repository.findAll().size()); // replaced, not added
    }

    @Test
    void saveNullPropertyThrows() {
        assertThrows(IllegalArgumentException.class, () -> repository.save(null));
    }

    @Test
    void saveNullIdThrows() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> repository.save(property(null, "Duplex")));

        assertTrue(e.getMessage().contains("must not be null"));
        assertTrue(repository.findAll().isEmpty()); // nothing was stored
    }

    @Test
    void updateMissingIdThrows() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> repository.update(property("LK-999", "Duplex")));

        assertTrue(e.getMessage().contains("LK-999"));
        assertTrue(repository.findAll().isEmpty()); // update did not add it
    }

    @Test
    void updateNullPropertyThrows() {
        assertThrows(IllegalArgumentException.class, () -> repository.update(null));
    }
}
