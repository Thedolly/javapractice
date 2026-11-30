package org.example.supereasystreamapi;

import java.util.List;

public class FindSumProductOfAllNo {

    public static void main(String[] args){

           List<Integer> list = List.of(44,56,4,2,34,21,212,34);

        long sum =   list.stream().mapToLong(Integer::longValue).reduce(0,(a,b) -> a+b);
        long product = list.stream().mapToLong(Integer::longValue).reduce(1,(a,b)->a*b);

        System.out.println("Sum = " + sum);
        System.out.println("Product = " + product);
    }
}
