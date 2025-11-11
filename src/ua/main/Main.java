package ua.main;

import ua.main.logistic.model.*;
import ua.main.logistic.repository.GenericRepository;

import java.io.FileReader;
import java.util.List;
import java.util.Optional;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import ua.main.service.file_tools.*;

public class Main {
    private static final Logger LOGGER = Logger.getLogger("ua.main.logistics");
    static {
        LOGGER.setLevel(Level.INFO);
        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL);
        LOGGER.addHandler(handler);
        LOGGER.setUseParentHandlers(false);
    }

    public static void main(String[] args) {

        System.out.println(">---Create repository---<");
        GenericRepository<Driver> driverRepo = new GenericRepository<>(driver -> driver.licenseNumber());

        GenericRepository<Vehicle> vehicleRepo = new GenericRepository<>(vehicle -> vehicle.getLicensePlate());

        List<Driver> drivers = FileReaderService.readDriversFromCSV("driver.csv");
        List<Vehicle> vehicles = FileReaderService.readVehiclesFromCSV("vehicle.csv");

        System.out.println("\n>---ADD items---<");
        for(Driver d: drivers)
            driverRepo.add(d);
        vehicleRepo.add(vehicles.getFirst());


        System.out.println("\n>---All drivers---<");
        driverRepo.getAll().forEach(System.out::println);
        System.out.println(vehicles.getFirst().toString());


        System.out.println("\n>---Identity search---<");
        Optional<Vehicle> foundVehicle = vehicleRepo.findByIdentity("AE0606EA");
        foundVehicle.ifPresent(v -> System.out.println("Find: " + v));

        Optional<Driver> notFoundDriver = driverRepo.findByIdentity("QW0000");
        if (notFoundDriver.isEmpty()) {
            System.out.println("Driver with license number QW0000 Not found");
        }

        System.out.println("\n>---Duplicates---<");
        System.out.println("ADD driver with license number AE0011EA:");

        Driver duplicateDriver = new Driver("Viktor", "Monelich", "QW1234");

        boolean isAdded = driverRepo.add(duplicateDriver);
        if (isAdded)
            System.out.println("Duplicate not found. return " + isAdded);
        else
            System.out.println("Duplicate found, return: " + isAdded);

        System.out.println("Drivers count: " + driverRepo.getAll().size());
    }
}