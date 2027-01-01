package Collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Comparable (natural order inside class) vs Comparator (custom external sorting)
class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks); // avoid subtraction overflow
    }

    @Override
    public String toString() {
        return name + "(" + marks + ")";
    }
}

public class CustomSortingDemo {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>(List.of(
                new Student("Ravi", 85),
                new Student("Amit", 92),
                new Student("Neha", 85)
        ));

        // Sort by marks DESC, then name ASC
        list.sort(Comparator.comparingInt((Student s) -> s.marks)
                .reversed()
                .thenComparing(s -> s.name));

        System.out.println("Custom sorted: " + list);
    }
}
