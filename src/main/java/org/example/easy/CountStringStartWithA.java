package org.example.easy;

import java.util.List;

public class CountStringStartWithA {

    public static void main(String[] args){

        List<String> list = List.of("Apple","Avacado", "anita","Manju");

       long count = list.stream().filter(s->s.startsWith("a")).count();

       System.out.println(count);
    }
}
