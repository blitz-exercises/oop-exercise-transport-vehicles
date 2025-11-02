package nl.blitz.oop.transport;

public abstract class Vehicle {

    private String model;

    private double weightKg;

    protected Vehicle(String model, double weightKg) {

    }

    public String getModel() {
        return null;
    }

    public double getWeightKg() {
        return 0;
    }

    public abstract String fuelType();

    public abstract String move();

    public abstract double rangeKm();

    public abstract int maxPassengers();

    public String printSpec() {
        return null;
    }

}
