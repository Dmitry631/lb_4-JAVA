package ua.main.logistic.model;


import ua.main.service.util.Utils;

public record Driver(String firstName, String lastName, String licenseNumber) implements CSVWritable{
    public Driver{
        if(!Utils.checkNamedData(firstName))
            throw new IllegalArgumentException("Incorrect name");
        if(!Utils.checkString(licenseNumber))
            throw new IllegalArgumentException("Empty licenseNumber");
    }

    public String toCSV(){
        return firstName + "," + lastName + "," + licenseNumber;
    }
}
