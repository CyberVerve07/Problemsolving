package java8stream;

public class Employee {

    private  String employeeName;
    private double salary;
    private String employeeDepartment;

      //Create a Constructor of the employee class


    public Employee(String employeeName, double salary, String employeeDepartment) {
        this.employeeName = employeeName;
        this.salary = salary;
        this.employeeDepartment = employeeDepartment;
    }

    //Create a getter methods of it


    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public String getEmployeeDepartment() {
        return employeeDepartment;
    }

    //Implement the toString method for the result


    @Override
    public String toString() {
        return "Employee{" +
                "employeeName='" + employeeName + '\'' +
                ", salary=" + salary +
                ", employeeDepartment='" + employeeDepartment + '\'' +
                '}';
    }
}
