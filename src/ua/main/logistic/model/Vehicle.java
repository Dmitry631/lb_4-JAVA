package ua.main.logistic.model;


import ua.main.service.util.Utils;

import java.util.Objects;

public class Vehicle implements CSVWritable{
    private String licensePlate;
    private String model;
    private double capacity;
    private VehicleType type;

    public Vehicle(String licensePlate, String model, double capacity, VehicleType type) {
        if(!Utils.checkLicensePlate(licensePlate))
            throw new IllegalArgumentException("Incorrect licensePlate");
        if(!Utils.checkNumber(capacity))
            throw new IllegalArgumentException("Capacity less zero");
        if(!Utils.checkString(model))
            throw new IllegalArgumentException("Incorrect model");

        this.licensePlate = licensePlate;
        this.model = model;
        this.capacity = capacity;
        this.type = type;
    }

    public String getLicensePlate() { return licensePlate; }
    public String getModel() { return model; }
    public double getCapacity() { return capacity; }
    public VehicleType getType() { return type; }

    @Override
    public String toString() {
        return "Vehicle{" +
                "licensePlate='" + licensePlate + '\'' +
                ", model='" + model + '\'' +
                ", capacity=" + capacity +
                ", type=" + type +
                '}';
    }
    public String toCSV(){
        return licensePlate + "," + model + "," + type + "," + capacity;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(licensePlate, vehicle.licensePlate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(licensePlate);
    }

}
