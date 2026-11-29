package org.example.supereasystreamapi;

import java.util.List;

public class ConvertNumberInListToSquare{

    public static void main(String[] args){

        List<Integer> list = List.of(5,4,55,84,66,3);

        list.stream().map(n->n*n).forEach(System.out::println);
    }
}
