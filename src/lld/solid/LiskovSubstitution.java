package lld.solid;

// L - Liskov Substitution Principle (LSP)
// Child class ko parent ki jagah bina kisi surprise/error ke use kar sakein.
// Ostrich bird hai par fly nahi karti - isliye fly() ko alag interface me rakha.
interface Bird {
    void eat();
}

interface Flyable {
    void fly();
}

class Sparrow implements Bird, Flyable {
    @Override
    public void eat() {
        System.out.println("Sparrow eating seeds");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

class Ostrich implements Bird {
    @Override
    public void eat() {
        System.out.println("Ostrich eating plants");
    }
}

public class LiskovSubstitution {
    public static void main(String[] args) {
        Flyable flyingBird = new Sparrow();
        flyingBird.fly();

        Bird ostrich = new Ostrich();
        ostrich.eat();
    }
}
