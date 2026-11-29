package org.example.supereasystreamapi;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Employee> emp = List.of(
                new Employee(1,"Dolly", "IT",50000),
                new Employee(2,"Naveen", "HR",40000),
                new Employee(3,"Ravi", "IT",70000),
                new Employee(4,"Anu", "ADMIN",30000)
        );

        emp.stream().filter(e->e.getDepartment().equals("IT")).forEach(System.out::println);
        emp.stream().map(e->e.getName()).forEach(System.out::println);
       List<String> list = emp.stream().map(Employee::getName).collect(Collectors.toList());
       System.out.println(list);
       emp.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);
       emp.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
      long count = emp.stream().filter(e->e.getDepartment().equals("IT")).count();
      System.out.println(count);

      Employee e = emp.stream().max(Comparator.comparing(Employee::getSalary)).get();
      System.out.println(e);
      Employee e1 = emp.stream().min(Comparator.comparing(Employee::getSalary)).get();
        System.out.println(e1);

       Employee e2 = emp.stream().filter(em->em.getDepartment().equals("IT")).findFirst().get();
        System.out.println(e2);

        boolean b = emp.stream().anyMatch(em->em.getDepartment().equals("HR"));

        System.out.println(b);

        boolean c = emp.stream().allMatch(em->em.getSalary() > 2000);
        System.out.println(c);

        emp.stream().map(Employee::getDepartment).distinct().forEach(System.out::println);
        List<String> li = emp.stream().map(Employee::getDepartment).distinct().toList();
        System.out.println(li);

        //difference way to create streams in java

       System.out.println(emp.stream());
    }
}