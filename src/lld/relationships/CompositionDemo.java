package lld.relationships;

// Composition (Strong HAS-A): Car apna Engine khud banati aur own karti hai.
// Car destroy hogi to uska Engine bhi saath me khatam hoga (no independent life).
class Engine {
    private final String type;

    public Engine(String type) {
        this.type = type;
    }

    public void start() {
        System.out.println(type + " engine started");
    }
}

class Car {
    private final String model;
    private final Engine engine; // andar hi create hota hai

    public Car(String model, String engineType) {
        this.model = model;
        this.engine = new Engine(engineType);
    }

    public void drive() {
        engine.start();
        System.out.println(model + " is moving");
    }
}

public class CompositionDemo {
    public static void main(String[] args) {
        Car car = new Car("Swift", "Petrol");
        car.drive();
    }
}
