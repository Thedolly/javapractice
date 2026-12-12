package org.example.easy;

import java.util.List;

public class CheckAnyNumDivisibleByThree {

    public static void main(String[] args){

        List<Integer> list = List.of(52,14,45,47,66,25,54,3);

        list.stream().filter(n->n%3==0).forEach(System.out::println);

    }
}
