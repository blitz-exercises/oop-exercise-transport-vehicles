package nl.blitz.oop.transport;

public abstract class Vehicle {

    private final String model;

    private final double weightKg;

    protected Vehicle(String model, double weightKg) {
        if(model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model cannot be null or blank.");
        }

        if(weightKg <= 0) {
            throw new IllegalArgumentException("Weight must be a positive number.");
        }

        this.model = model;
        this.weightKg = weightKg;
    }

    public String getModel() {
        return model;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public abstract String fuelType();

    public abstract String move();

    public abstract double rangeKm();

    public abstract int maxPassengers();

    public String printSpec() {
        return String.format(
            "Model: %s | Weight: %.1f kg | Fuel: %s | Range: %.1f km | Seats: %d | Moves: %s",
            getModel(),
            getWeightKg(),
            fuelType(),
            rangeKm(),
            maxPassengers(),
            move()
        );
    }

}
