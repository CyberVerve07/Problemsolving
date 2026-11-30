package java8stream;

import java.util.*;
import java.util.stream.Collectors;

public class Demo9 {
  public   static void main() {

      List<Employee2> secondHighestSalary=new ArrayList<>(Arrays.asList(
              new Employee2("Aditya","It",101,80000),
              new Employee2("Rachid","Hr",103,90000),
              new Employee2("Kartik","Manager",607,92000),
              new Employee2("Kartika","It",105,42000),
              new Employee2("Ram","CEO",777,120000),
              new Employee2("Hairbrush","Ceo",320,91000)

      ));

      Optional<Employee2> first = secondHighestSalary.stream()
              .sorted(Comparator.comparingDouble(emp -> emp.getSalary() * -1))
              .skip(1)
              .findFirst();
      System.out.println("The Second highest salary is "+first);

  }
}
