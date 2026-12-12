package org.example.easy;

import java.util.List;

public class CheckAllElementsArePositive {

    public static void main(String[] args){

        List<Integer> list = List.of(3,65,4,23,0,-5,-88,-8);

       boolean b = list.stream().allMatch(n->n>0);

       System.out.println(b);
    }
}
