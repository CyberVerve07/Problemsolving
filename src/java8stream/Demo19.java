package java8stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Demo19 {
    static void main() {
        //We have a list of employee find the first 2 employess whos ehighest paid employees

        List<HighestPaidEmployee>emp=new ArrayList<>(Arrays.asList(
                new HighestPaidEmployee(101,"Aditya","IT",80000),
                new HighestPaidEmployee(102,"Prachi","Hr",40000),
                new HighestPaidEmployee(104,"Anup","HM",56000),
                new HighestPaidEmployee(108,"Anish","It",54000),
                new HighestPaidEmployee(111,"Aryan","Agniveer",34000),
                new HighestPaidEmployee(112,"Moxi","Ai/ML",92000),
                new HighestPaidEmployee(113,"Ashish","It",82000)

        ));

        List<HighestPaidEmployee> result = emp.stream()
                .sorted(Comparator.comparingDouble(employee ->-1* employee.getSalary()))
                .limit(2)
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
