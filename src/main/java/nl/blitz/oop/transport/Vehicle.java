package nl.blitz.oop.transport;

public abstract class Vehicle {

    private String model;

    private double weightKg;

    protected Vehicle(String model, double weightKg) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model cannot be empty");
        } else if (weightKg <= 0) {
            throw new IllegalArgumentException("Weight needs to be positive");
        }

        this.model = model;
        this.weightKg = weightKg;
    }

    public String getModel() {
        return this.model;
    }

    public double getWeightKg() {
        return this.weightKg;
    }

    public abstract String fuelType();

    public abstract String move();

    public abstract double rangeKm();

    public abstract int maxPassengers();

    public String printSpec() {
        return "Vehicle Info[Model: " + this.getModel() + " Weight in kg: " + this.getWeightKg() + "]";
    }

}
