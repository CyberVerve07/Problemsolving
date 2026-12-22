package interviewfavquestions;

public class Worker1 {
    private String name;
    private double salary;
    private String department;
    //Create a Constructor


    public Worker1(String name, double salary, String department) {
        this.name = name;
        this.salary = salary;
        this.department = department;
    }


    //Create a getters methods


    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    //Create a to string methods

    @Override
    public String toString() {
        return "Worker1{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}
