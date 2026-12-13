package org.example.moderate;

import org.example.supereasystreamapi.Employee;

import java.util.Comparator;
import java.util.List;

public class SortListOfEmployeeBySalary {

    public static void main(String[] args){

        List<Employee> emp = List.of(
                new Employee(25,"Rakhi","Computer science",50000),
                new Employee(22,"jack"," Mechnical",65000),
                new Employee(28,"yuvi","Electrical",588000),
                new Employee(65,"Rohan","Computer science",654000),
                new Employee(21,"Kiran","Electrical ",563000),
                new Employee(23,"chinki","IT",500590),
                new Employee(54,"lucky","AI",5869000)

        );

        emp.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);
    }
}
