package lld.relationships;

// Association: do independent classes sirf interact karti hain (no ownership).
// Doctor aur Patient dono ek doosre ke bina exist kar sakte hain.
class Patient {
    private final String name;

    public Patient(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Doctor {
    private final String name;

    public Doctor(String name) {
        this.name = name;
    }

    public void checkUp(Patient patient) {
        System.out.println("Dr. " + name + " is checking " + patient.getName());
    }
}

public class AssociationDemo {
    public static void main(String[] args) {
        Doctor doc = new Doctor("Sharma");
        Patient p = new Patient("Rahul");
        doc.checkUp(p);
    }
}
