package nl.blitz.oop.transport;

public class Bicycle extends Vehicle {

    private boolean hasGears;

    public Bicycle(String model, double weightKg, boolean hasGears) {

        super(model, weightKg);

    }

    @Override

    public String fuelType() {
        return null;
    }

    @Override

    public String move() {
        return null;
    }

    @Override

    public double rangeKm() {
        return 0;
    }

    @Override

    public int maxPassengers() {
        return 0;
    }

}
