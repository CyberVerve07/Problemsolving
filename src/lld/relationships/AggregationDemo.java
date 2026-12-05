package lld.relationships;

import java.util.List;

// Aggregation (Weak HAS-A): Department ke paas Teachers hain,
// par agar Department band bhi ho jaye to Teacher object exist karta rahega.
class Teacher {
    private final String name;

    public Teacher(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Department {
    private final String deptName;
    private final List<Teacher> teachers; // bahar se pass kiye jaate hain

    public Department(String deptName, List<Teacher> teachers) {
        this.deptName = deptName;
        this.teachers = teachers;
    }

    public void showStaff() {
        System.out.print(deptName + " teachers: ");
        for (Teacher t : teachers) {
            System.out.print(t.getName() + " ");
        }
        System.out.println();
    }
}

public class AggregationDemo {
    public static void main(String[] args) {
        Teacher t1 = new Teacher("Amit");
        Teacher t2 = new Teacher("Neha");

        Department cs = new Department("CS", List.of(t1, t2));
        cs.showStaff();
    }
}
