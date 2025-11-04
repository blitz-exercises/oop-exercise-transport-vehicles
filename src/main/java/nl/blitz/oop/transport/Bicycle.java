package nl.blitz.oop.transport;

public class Bicycle extends Vehicle {

    private final boolean hasGears;

    public Bicycle(String model, double weightKg, boolean hasGears) {

        super(model, weightKg);
    
        this.hasGears = hasGears;
    }

    @Override

    public String fuelType() {
        return "human";
    }

    @Override

    public String move() {
        return  "rides";
    }

    @Override

    public double rangeKm() {
        return 50;
    }

    @Override

    public int maxPassengers() {
        return 1;
    }

}
