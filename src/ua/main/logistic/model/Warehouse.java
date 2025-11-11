package ua.main.logistic.model;

import ua.main.service.util.Utils;

public record Warehouse(String name, String location) implements CSVWritable{
    public Warehouse{
        if(!Utils.checkString(name))
            throw new IllegalArgumentException("Incorrect name");
        else if(!Utils.checkString(location))
            throw new IllegalArgumentException("Incorrect location");
    }

    public String toCSV(){
        return name + "," + location;
    }
}
