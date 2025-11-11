package ua.main.logistic.model;

import ua.main.service.util.Utils;

public record Route(String origin, String destination, double distance) implements CSVWritable{
    public Route{
        if(!Utils.checkString(origin))
            throw new IllegalArgumentException("Incorrect origin");
        if(!Utils.checkString(destination))
            throw new IllegalArgumentException("Incorrect destination");
        if(!Utils.checkDistance(distance))
            throw new IllegalArgumentException("Distance less zero");
    }

    public String toCSV(){
        return origin + "," + destination + "," + distance;
    }
}
