package nl.blitz.oop.transport;

import java.util.ArrayList;

public class Demo {

    public static void main(String[] args) {
        ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();
        vehicles.add(new Car("Opel", 300, 30, 5, 4));
        vehicles.add(new Bicycle("Mountain bike", 10, true));
        vehicles.add(new Bus("Bus brand", 800, 120, 9, 40));

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.printSpec());
        }
    }

}
