package ua.main.logistic.model;


import ua.main.service.util.Utils;

public record Shipment(Vehicle vehicle, Route route, String cargo, ShipmentStatus status, String shipmentDate) implements CSVWritable{
    public Shipment{
        if(!Utils.checkString(cargo))
            throw new IllegalArgumentException("Incorrect cargo");
        if(!Utils.checkDate(shipmentDate))
            throw new IllegalArgumentException("Incorrect date");
    }

    public String toCSV(){
        return vehicle.toCSV() + "," + route.toCSV() + "," + cargo + "," + status + "," + shipmentDate;
    }
}
