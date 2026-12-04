package java8stream;

public class HighestPaidEmployee {
    private long id;
    private String name;
    private String department;
    private  double salary;

    //Create the Constructor


    public HighestPaidEmployee(long id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }


    //Create the getters

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

     //Create the to String method


    @Override
    public String toString() {
        return "HighestPaidEmployee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}


