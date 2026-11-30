package org.example.supereasystreamapi;

import java.util.List;
import java.util.Optional;

public class FindFirstNoGreaterThanTen {

    public static void main(String[] args){

        List<Integer> list =  List.of(33,23,65,34,13,11,7);

       // List<Integer> a = list.stream().filter(n->n>10).toList();

        Optional<Integer> result = list.stream().filter(n-> n>10).findFirst();

        System.out.println(result.orElse(null));
    }
}
