package org.example.easy;

import java.util.List;

public class FindDistinctElements {

    public static void main(String[] args){

        List<Integer> list = List.of(21,36,22,45,65,21,36,1,1,8,45);

        list.stream().distinct().forEach(System.out::println);


    }
}
