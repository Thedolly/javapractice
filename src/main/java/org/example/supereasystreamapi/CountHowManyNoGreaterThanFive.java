package org.example.supereasystreamapi;

import java.util.List;

public class CountHowManyNoGreaterThanFive {

    public static void main(String[] args){

        List<Integer> list =  List.of(33,45,67,32,76,87,3,21,1);

        Long num = list.stream().filter(n->n>5).count();

        System.out.println(num);

    }
}
