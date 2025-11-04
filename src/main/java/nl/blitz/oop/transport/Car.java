package nl.blitz.oop.transport;

public class Car extends Vehicle {

    private final double tankLiters;

    private final double litersPer100km;

    private final int seats;

    public Car(String model, double weightKg, double tankLiters, double litersPer100km, int seats) {

        super(model, weightKg);

        if(tankLiters <= 0){
            throw new IllegalArgumentException("Tank liters must be a positive number.");
        }

        if(litersPer100km <= 0){
            throw new IllegalArgumentException("Liters per 100km must be a positive number.");
        }
        
        if(seats <= 0){
            throw new IllegalArgumentException("Seats must be a positive number.");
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
        return (tankLiters / litersPer100km) * 100;
    }

    @Override

    public int maxPassengers() {
        return seats;
    }

}
