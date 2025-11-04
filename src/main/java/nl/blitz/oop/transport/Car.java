package nl.blitz.oop.transport;

public class Car extends Vehicle {

    private double tankLiters;

    private double litersPer100km;

    private int seats;

    public Car(String model, double weightKg, double tankLiters, double litersPer100km, int seats) {

        super(model, weightKg);
        if (tankLiters <= 0) {
            throw new IllegalArgumentException("Tank liters must be more than 0");
        } else if (litersPer100km <= 0) {
            throw new IllegalArgumentException("Liters per 100 km liters must be more than 0");
        } else if (seats <= 0) {
            throw new IllegalArgumentException("seats must be more than 0");
        }
        this.tankLiters = tankLiters;
        this.litersPer100km = litersPer100km;
        this.seats = seats;
    }

    @Override

    public String fuelType() {
        return "gasoline";
    }

    @Override

    public String move() {
        return "drives";
    }

    @Override

    public double rangeKm() {
        return ((this.tankLiters / this.litersPer100km) * 100);
    }

    @Override

    public int maxPassengers() {
        return this.seats;
    }

}
