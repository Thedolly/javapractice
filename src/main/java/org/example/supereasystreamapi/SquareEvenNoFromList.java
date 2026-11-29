package org.example.supereasystreamapi;

import java.util.List;

public class SquareEvenNoFromList {

    public static void main(String[] args){

        List<Integer> list = List.of(2,54,56,78,43,23,8);

        List<Integer> result = list.stream().filter(n->n%2==0).map(n-> n*n).toList();
        System.out.println(result);

    }
}
