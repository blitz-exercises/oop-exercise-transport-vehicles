package nl.blitz.oop.transport;

public class Bus extends Vehicle {

    private double tankLiters;

    private double litersPer100km;

    private int seats;

    public Bus(String model, double weightKg, double tankLiters, double litersPer100km, int seats) {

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
