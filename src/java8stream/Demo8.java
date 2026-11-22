package java8stream;

import Collection.Set.TreeSet.Employe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo8 {
    public static void main(String[] args) {


        //So from a list of employee found the first employee whose salary is greater then 50k

        List<Employee>employees=new ArrayList<>(Arrays.asList(
                new Employee("Aditya",60000,"IT"),
                new Employee("Rachin",25000,"HR"),
                new Employee("Ashish",100000,"IT"),
                new Employee("Rahul",90020,"Ma"),
                new Employee("Priyanka",93030,"PWD")
        ));

        List<Employee> result = employees.stream()
                .filter(emp -> emp.getSalary() > 50000)
                .limit(1)
                .collect(Collectors.toList());
        System.out.println(result);



    }
}
