package nl.blitz.oop.transport;

import java.util.ArrayList;
import java.util.List;

public class Demo {

    public static void main(String[] args) {

        List<Vehicle> vehicles = new ArrayList<>();

        Car car1 = new Car("BMW", 1000, 100, 10, 4);
        Car car2 = new Car("Mercedes", 1500, 150, 15, 2);
        Bicycle bicycle1 = new Bicycle("BMX", 100, true);
        Bicycle bicycle2 = new Bicycle("BMX", 100, false);
        Bus bus1 = new Bus("Volvo", 1000, 100, 10, 4);
        Bus bus2 = new Bus("Volvo", 1500, 150, 15, 2);

        vehicles.add(car1);
        vehicles.add(car2);
        vehicles.add(bicycle1);
        vehicles.add(bicycle2);
        vehicles.add(bus1);
        vehicles.add(bus2);

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.printSpec());
        }

    }

}
