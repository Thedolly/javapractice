package org.example.easy;

import java.util.Comparator;
import java.util.List;

public class SecondHighestNumUsingList {

    public static void main(String[] args){

        List<Integer> list = List.of(85,56,14,12,01,32,55);

        int n = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

        System.out.println(n);
    }
}
