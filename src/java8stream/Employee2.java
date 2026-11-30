package java8stream;

public class Employee2 {
    private String name;
    private  String department;
    private long id;
    private double salary;
    //Create an Constructor of the fields


    public Employee2(String name, String department, long id, double salary) {
        this.name = name;
        this.department = department;
        this.id = id;
        this.salary = salary;
    }
    //Create the getters methods

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public long getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }
    //Implement the to string method


    @Override
    public String toString() {
        return "Employee2{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", id=" + id +
                ", salary=" + salary +
                '}';
    }
}
