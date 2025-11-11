package ua.main.service.file_tools;

import ua.main.logistic.model.*;
import ua.main.logistic.exceptions.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class FileReaderService {
    private static final Logger logger = Logger.getLogger(FileReaderService.class.getName());

    public static List<Driver> readDriversFromCSV(String filename) {
        List<Driver> drivers = new ArrayList<>();
        Logger logger = Logger.getLogger(FileReaderService.class.getName());

        logger.info("Start reading drivers from file: " + filename);

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length != 3) {
                        throw new InvalidDataException("Incorrect number of fields: " + line);
                    }

                    Driver driver = new Driver(parts[0].trim(), parts[1].trim(), parts[2].trim());
                    drivers.add(driver);
                    logger.info("Driver created: " + driver);

                } catch (IllegalArgumentException | InvalidDataException e) {
                    logger.severe("Error creating driver: " + e.getMessage());
                }
            }

            if (drivers.isEmpty()) {
                throw new RuntimeException("!!!File is empty: " + filename);
            }

        } catch (FileNotFoundException e) {
            throw  new IllegalArgumentException("File not found: " + filename);
        } catch (IOException e) {
            logger.severe("IO error reading file: " + filename + ": " + e.getMessage());
        }

        logger.info("Finished reading file: " + filename);
        return drivers;
    }

    public static List<Vehicle> readVehiclesFromCSV(String filename) {
        List<Vehicle> vehicles = new ArrayList<>();
        Logger logger = Logger.getLogger(FileReaderService.class.getName());

        logger.info("Start reading vehicles from file: " + filename);

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length != 4) {
                        throw new InvalidDataException("Incorrect number of fields: " + line);
                    }

                    String licensePlate = parts[0].trim();
                    String model = parts[1].trim();
                    double capacity = Integer.parseInt(parts[2].trim());
                    VehicleType type = VehicleType.valueOf(parts[3].trim().toUpperCase());

                    Vehicle vehicle = new Vehicle(licensePlate, model, capacity, type);
                    vehicles.add(vehicle);
                    logger.info("Vehicle created: " + vehicle);

                } catch (IllegalArgumentException | InvalidDataException e) {
                    logger.severe("Error creating vehicle: " + e.getMessage());
                }
            }
            if (vehicles.isEmpty()) {
                throw new RuntimeException("!!!File is empty: " + filename);
            }

        } catch (FileNotFoundException e) {
            throw  new IllegalArgumentException("File not found: " + filename);
        } catch (IOException e) {
            logger.severe("IO error reading file: " + filename + ": " + e.getMessage());
        }

        logger.info("Finished reading file: " + filename);
        return vehicles;
    }

    public static List<Route> readRoutesFromCSV(String filename) {
        List<Route> routes = new ArrayList<>();
        Logger logger = Logger.getLogger(FileReaderService.class.getName());

        logger.info("Start reading routes from file: " + filename);

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length != 3) {
                        throw new InvalidDataException("Incorrect number of fields: " + line);
                    }

                    String origin = parts[0].trim();
                    String destination = parts[1].trim();
                    double distance = Double.parseDouble(parts[2].trim());

                    Route route = new Route(origin, destination, distance);
                    routes.add(route);
                    logger.info("Route created: " + route);

                } catch (IllegalArgumentException | InvalidDataException e) {
                    logger.severe("Error creating route: " + e.getMessage());
                }
            }
            if (routes.isEmpty()) {
                throw new RuntimeException("!!!File is empty: " + filename);
            }
        } catch (FileNotFoundException e) {
            throw  new IllegalArgumentException("File not found: " + filename);
        } catch (IOException e) {
            logger.severe("IO error reading file: " + filename + ": " + e.getMessage());
        }

        logger.info("Finished reading file: " + filename);
        return routes;
    }


    public static List<Warehouse> readWarehousesFromCSV(String filename) {
        List<Warehouse> warehouses = new ArrayList<>();
        Logger logger = Logger.getLogger(FileReaderService.class.getName());

        logger.info("Start reading warehouses from file: " + filename);

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                try {
                    String[] parts = line.split(",");
                    if (parts.length != 2) {
                        throw new InvalidDataException("Incorrect number of fields at line " + lineNumber + ": " + line);
                    }

                    String name = parts[0].trim();
                    String city = parts[1].trim();

                    Warehouse warehouse = new Warehouse(name, city);
                    warehouses.add(warehouse);
                    logger.info("Warehouse created: " + warehouse);

                } catch (IllegalArgumentException | InvalidDataException e) {
                    logger.severe("Error creating warehouse at line " + lineNumber + ": " + e.getMessage());
                }
            }

            if (warehouses.isEmpty()) {
                throw new RuntimeException("!!!File is empty: " + filename);
            }

        } catch (FileNotFoundException e) {
            throw  new IllegalArgumentException("File not found: " + filename);
        } catch (IOException e) {
            logger.severe("IO error reading file: " + filename + ": " + e.getMessage());
        }




        logger.info("Finished reading file: " + filename);
        return warehouses;
    }



    public static List<Shipment> readShipmentsFromCSV(String filename) {
        List<Shipment> shipments = new ArrayList<>();
        Logger logger = Logger.getLogger(FileReaderService.class.getName());

        logger.info("Start reading shipments from file: " + filename);

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] p = line.split(",");
                if (p.length != 9) {
                    logger.severe("Incorrect number of fields at line " + lineNumber + ": " + line);
                    continue;
                }
                try {
                    Vehicle vehicle = new Vehicle(
                            p[0].trim(),
                            p[1].trim(),
                            Double.parseDouble(p[2].trim()),
                            VehicleType.valueOf(p[3].trim().toUpperCase())
                    );
                    Route route = new Route(p[4].trim(), p[5].trim(), Double.parseDouble(p[6].trim()));
                    String cargo = p[7].trim();
                    ShipmentStatus status = ShipmentStatus.valueOf(p[8].trim().toUpperCase());
                    String date = p[9].trim();

                    Shipment shipment = new Shipment(vehicle, route, cargo, status, date);
                    shipments.add(shipment);
                    logger.info("Shipment created at line " + lineNumber + ": " + shipment);

                } catch (IllegalArgumentException e) {
                    logger.severe("Error creating shipment at line " + lineNumber + ": " + e.getMessage());
                }
            }
            if (shipments.isEmpty()) {
                throw new RuntimeException("File is empty: " + filename);
            }
        } catch (FileNotFoundException e) {
            throw  new IllegalArgumentException("File not found: " + filename);
        } catch (IOException e) {
            logger.severe("IO error reading file: " + filename + ": " + e.getMessage());
        }

        logger.info("Finished reading file: " + filename);
        return shipments;
    }



}

