package org.example.supereasystreamapi;

import java.util.Comparator;
import java.util.List;

public class MaxNoInList {

    public static void main(String[] args){

        List<Integer> list  = List.of(555,6859,78);

        int max = list.stream().max(Comparator.comparing(a->a)).get();

        System.out.println(max);
    }
}
