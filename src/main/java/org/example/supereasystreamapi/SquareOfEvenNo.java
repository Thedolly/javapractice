package org.example.supereasystreamapi;

import java.util.List;

public class SquareOfEvenNo {

    public static void main(String[] args){

        List<Integer> list = List.of(5,2,8,6,3);

        List<Integer> li = list.stream().filter(e-> e%2==0).map(num->num*num).toList();

        System.out.println(li);
    }
}
