package lld.solid;

// I - Interface Segregation Principle (ISP)
// Kisi class ko zabardasti aise methods implement karne par majboor mat karo jo wo use hi na kare.
// Ek bade Worker interface ko chhote focused interfaces me tod diya.
interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

class HumanWorker implements Workable, Eatable {
    @Override
    public void work() {
        System.out.println("Human working");
    }

    @Override
    public void eat() {
        System.out.println("Human taking lunch break");
    }
}

class RobotWorker implements Workable {
    @Override
    public void work() {
        System.out.println("Robot working 24x7");
    }
    // Robot ko eat() implement karne ki zaroorat nahi padi
}

public class InterfaceSegregation {
    public static void main(String[] args) {
        Workable human = new HumanWorker();
        Workable robot = new RobotWorker();
        human.work();
        robot.work();
    }
}
