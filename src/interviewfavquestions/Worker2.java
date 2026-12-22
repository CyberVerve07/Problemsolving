package interviewfavquestions;

public class Worker2 {
    private String name;
    private double salary;
    private  long id;
    private  String department;

    public Worker2(String name, double salary, long id, String department) {
        this.name = name;
        this.salary = salary;
        this.id = id;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Worker2{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", id=" + id +
                ", department='" + department + '\'' +
                '}';
    }
}
