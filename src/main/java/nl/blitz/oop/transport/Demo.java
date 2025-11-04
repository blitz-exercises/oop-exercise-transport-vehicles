package nl.blitz.oop.transport;

import java.util.ArrayList;
import java.util.List;

public class Demo {

    public static void main(String[] args) {

        // Create a list of mixed vehicles
        List<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(new Car("BMW", 1450.0, 50.0, 7.7, 5));
        vehicles.add(new Bicycle("Romet", 12.5, true));
        vehicles.add(new Bus("Mercedes", 8000.0, 200.0, 25.0, 40));

        // Iterate and print specs using polymorphism
        for (Vehicle v : vehicles) {
            System.out.println(v.printSpec());
        }

    }
}