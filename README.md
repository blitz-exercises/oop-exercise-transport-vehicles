# OOP Exercise - Transport Vehicles

## Story

Eindhoven is preparing for its first "Move Smart" festival: a day-long event where families can try out different 
ways to travel across the city's new car-free boulevards. The city wants a single announcer system to present every 
vehicle—no matter the type—and to compute simple metrics like estimated range and passenger capacity without 
special-casing each model. The system must be future-proof: today it will handle cars, bicycles, and buses; tomorrow 
it might include electric scooters, cargo bikes, or hydrogen shuttles. City Hall insists on one contract for all 
vehicles, so the announcer can treat them uniformly.

The festival director describes the constraints:

- Every vehicle has a model name and a weight (kg). If those are wrong, the record must be rejected immediately.
- The announcer needs to ask any vehicle for:
  - fuel type (e.g., "gasoline", "diesel", "electric", "human")
  - a short movement verb (e.g., "drives", "rides", "pedals") for stage narration
  - an estimated range (km) based on what that vehicle uses (fuel/energy/human effort)
  - maximum passengers (e.g., 1 for a bike, 4–5 for a car, much more for a bus)
- The announcer wants a single formatted spec line it can print on cards for visitors, something like:
  ```
  Model: CityRunner | Weight: 1450.0 kg | Fuel: gasoline | Range: 650.0 km | Seats: 5 | Moves: drives
  ```
- Cars in Eindhoven provide fuel tank size (L) and consumption per 100 km; city engineers expect realistic values 
and proper validation.
- Bicycles declare whether they have gears (yes/no). They use human power; range is a planning number for family 
routes, not infinite.
- Buses store tank size (L), consumption per 100 km, and seat count; the announcer must use the same uniform questions.
- The system must be extensible—new vehicle types should "just work" if they honor the same contract.
- The festival team will load a mixed list of vehicles and expects consistent output without type checks or 
special branches.

## Requirements

Your mission: design a small object model that the announcer can rely on—strict validation, a single abstract 
contract, and concrete vehicles that compute their own details. The announcer must only know "it's a vehicle."

### Technical Requirements

1. **Abstract Vehicle Class**: Create an abstract `Vehicle` class that defines the contract for all vehicles
2. **Concrete Implementations**: Implement `Car`, `Bicycle`, and `Bus` classes that extend `Vehicle`
3. **Validation**: All constructors must validate inputs and throw `IllegalArgumentException` for invalid data
4. **Polymorphism**: The `Demo` class must demonstrate polymorphism using a `List<Vehicle>` without type checks
5. **Encapsulation**: All fields must be private
6. **No Wildcard Imports**: Use explicit imports only

## Implementation Tasks

### Vehicle.java
- Implement constructor with validation for `model` (not null, not blank) and `weightKg` (positive)
- Implement `getModel()` and `getWeightKg()` getters
- Implement `printSpec()` method that formats vehicle information
- Define abstract methods: `fuelType()`, `move()`, `rangeKm()`, `maxPassengers()`

### Car.java
- Extend `Vehicle`
- Implement constructor with validation for `tankLiters`, `litersPer100km`, and `seats` (all positive)
- Implement abstract methods:
  - `fuelType()`: return "gasoline" or "diesel"
  - `move()`: return "drives"
  - `rangeKm()`: calculate using formula `(tankLiters / litersPer100km) * 100`
  - `maxPassengers()`: return seat count

### Bicycle.java
- Extend `Vehicle`
- Implement constructor accepting `hasGears` boolean
- Implement abstract methods:
  - `fuelType()`: return "human"
  - `move()`: return "pedals" or "rides"
  - `rangeKm()`: return a planning number (e.g., 50.0 km)
  - `maxPassengers()`: return 1

### Bus.java
- Extend `Vehicle`
- Implement constructor with validation for `tankLiters`, `litersPer100km`, and `seats` (all positive)
- Implement abstract methods:
  - `fuelType()`: return "diesel"
  - `move()`: return "drives"
  - `rangeKm()`: calculate using formula `(tankLiters / litersPer100km) * 100`
  - `maxPassengers()`: return seat count

### Demo.java
- Create a `List<Vehicle>` containing mixed vehicle types
- Iterate through the list and print each vehicle's spec using `printSpec()`
- Demonstrate polymorphism without using `instanceof` checks

## Learning Objectives

- Understand abstract classes and methods
- Practice inheritance and polymorphism
- Implement proper encapsulation with private fields
- Learn constructor validation and exception handling
- Design extensible object models with a single contract
- Use polymorphism to write code that works with multiple types uniformly

## Building and Running

### Prerequisites
- Java 21 or higher
- Maven 3.6+ installed

### Build the Project
```bash
mvn clean compile
```

### Run the Demo
```bash
mvn exec:java -Dexec.mainClass="nl.blitz.oop.transport.Demo"
```

### Run Tests (if implemented)
```bash
mvn test
```

## Project Structure

```
oop-exercise-transport-vehicles/
├── src/
│   └── main/
│       └── java/
│           └── nl/
│               └── blitz/
│                   └── oop/
│                       └── transport/
│                           ├── Vehicle.java
│                           ├── Car.java
│                           ├── Bicycle.java
│                           ├── Bus.java
│                           └── Demo.java
├── pom.xml
└── README.md
```

## Notes

- This is a learning exercise—complete the TODOs in the source files
- The solution folder contains fully implemented versions (excluded from git)
- Follow clean code principles: meaningful names, single responsibility, proper validation
- Use logging instead of `System.out.println` where appropriate

