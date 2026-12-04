package java8stream;

public class CountEmployess {
    private long id;
    private  String name;
    private String department;
    private double salary;

     //Create a constructor of it

    public CountEmployess(long id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

       //Create a getters methods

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
     //Create a to string method


    @Override
    public String toString() {
        return "CountEmployess{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}
