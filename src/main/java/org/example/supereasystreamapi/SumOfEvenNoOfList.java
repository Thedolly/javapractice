package org.example.supereasystreamapi;

import java.util.List;

public class SumOfEvenNoOfList {

    public static void main(String[] args){

        List<Integer> list = List.of(8,4,1,1,5,6,2);

        int sum = list.stream().filter(n->n%2==0).reduce(0,(a,b)->a+b);
        System.out.println("Sum = " + sum);


    }
}
