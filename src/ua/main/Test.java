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

public class Test {
    public static void main(String[] argv){
        List<Driver> drivers = FileReaderService.readDriversFromCSV("driver.csv");
    }
}
