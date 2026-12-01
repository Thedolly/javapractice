package org.example.easy;

import java.util.List;

public class AvgOfAllNoInList {

    public static void main(String[] args){

        List<Integer> list = List.of(4,5,1,1,3,6,8);
       long n = list.stream().count();
       //list.stream().mapToLong(Integer::longValue).average();
       long num = list.stream().mapToLong(Integer::longValue).reduce(0,(a,b)->a+b)/n;

       System.out.println(num);
    }
}
