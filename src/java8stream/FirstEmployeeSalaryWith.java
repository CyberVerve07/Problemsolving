package java8stream;

public class FirstEmployeeSalaryWith {
    private  long id;
    private String employeeName;
    private  String employeeDepartment;
    private  double salary;

      //Create a constructor of it


    public FirstEmployeeSalaryWith(long id, String employeeName, String employeeDepartment, double salary) {
        this.id = id;
        this.employeeName = employeeName;
        this.employeeDepartment = employeeDepartment;
        this.salary = salary;
    }

    //Add the greeters and setters method of it

    public long getId() {
        return id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeDepartment() {
        return employeeDepartment;
    }

    public double getSalary() {
        return salary;
    }
    //Need to implement the tostring method

    @Override
    public String toString() {
        return "FirstEmployeeSalaryWith{" +
                "id=" + id +
                ", employeeName='" + employeeName + '\'' +
                ", employeeDepartment='" + employeeDepartment + '\'' +
                ", salary=" + salary +
                '}';
    }
}
