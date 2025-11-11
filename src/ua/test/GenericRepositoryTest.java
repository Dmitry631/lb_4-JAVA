package ua.test;

import ua.main.logistic.model.Driver;
import ua.main.logistic.repository.GenericRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GenericRepositoryTest {

    private GenericRepository<Driver> driverRepo;
    private final Driver driver1 = new Driver("Test", "User", "ID123");
    private final Driver driver2 = new Driver("Another", "User", "ID456");

    @BeforeEach
    void setUp() {
        driverRepo = new GenericRepository<>(Driver::licenseNumber);
    }

    @Test
    @DisplayName("ADD unique item")
    void testAddItem_Success() {
        assertTrue(driverRepo.add(driver1));
        assertEquals(1, driverRepo.getAll().size());
    }

    @Test
    @DisplayName("Duplicate")
    void testAddDuplicateItem() {
        driverRepo.add(driver1);
        Driver duplicateDriver = new Driver("Different", "Name", "ID123");

        assertFalse(driverRepo.add(duplicateDriver));
        assertEquals(1, driverRepo.getAll().size());
    }

    @Test
    @DisplayName("Search existing item by ID")
    void testFindByIdentity_Found() {
        driverRepo.add(driver1);
        driverRepo.add(driver2);

        Optional<Driver> found = driverRepo.findByIdentity("ID123");
        assertTrue(found.isPresent());
        assertEquals(driver1, found.get());
    }

    @Test
    @DisplayName("Search non-existent item by ID")
    void testFindByIdentity_NotFound() {
        driverRepo.add(driver1);
        Optional<Driver> notFound = driverRepo.findByIdentity("ID999");
        assertTrue(notFound.isEmpty());
    }

    @Test
    @DisplayName("Remove existing item")
    void testRemoveItem_Success() {
        driverRepo.add(driver1);
        assertTrue(driverRepo.remove(driver1));
        assertEquals(0, driverRepo.getAll().size());
    }

    @Test
    @DisplayName("getAll method must be return save copy")
    void testGetAllReturnsDefensiveCopy() {
        driverRepo.add(driver1);
        List<Driver> allDrivers = driverRepo.getAll();
        allDrivers.clear();

        assertEquals(1, driverRepo.getAll().size());
    }

    @Test
    @DisplayName("Add null element")
    void testAddNullItem() {
        assertFalse(driverRepo.add(null));
        assertEquals(0, driverRepo.getAll().size());
    }

    @Test
    @DisplayName("Found item bu null ID")
    void testFindByIdentityWithNull() {
        driverRepo.add(driver1);
        Optional<Driver> found = driverRepo.findByIdentity(null);
        assertTrue(found.isEmpty());
    }
}