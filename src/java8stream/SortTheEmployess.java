package java8stream;

public class SortTheEmployess {
    private  long id;
    private  String name;
    private  String department;
    private  double salary;
    //Create an Constructor of it


    public SortTheEmployess(long id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
     //Generate a getter method of it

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
    //Create a toString method of it

    @Override
    public String toString() {
        return "SortTheEmployess{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}
