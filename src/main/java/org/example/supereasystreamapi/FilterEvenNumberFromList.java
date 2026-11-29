package org.example.supereasystreamapi;

import java.util.List;

public class FilterEvenNumberFromList {

    public static void main(String[] args){

        List<Integer> list = List.of(3,6,8,4,21,65,46,55);

        list.stream().filter(n->n%2==0).forEach(System.out::println);
    }
}
