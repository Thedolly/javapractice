package org.example.easy;

import java.util.Comparator;
import java.util.List;

public class SortListInAscenDescen {

    public static void main(String[] args){

        List<Integer> list = List.of(4,5,28,1,12,5,6);

        list.stream().sorted().forEach(System.out::println);
        list.stream().sorted(Comparator.reverseOrder()).distinct().forEach(System.out::println);
    }
}
