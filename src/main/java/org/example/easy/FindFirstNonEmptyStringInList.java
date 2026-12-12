package org.example.easy;

import java.util.List;

public class FindFirstNonEmptyStringInList {

    public static void main(String[] args){

        List<String> list = List.of("hygyg","vgfjy","", " ","jgygygy","");

    int b = Math.toIntExact(list.stream().filter(n -> n.equals("")).count());

        System.out.println(b);
    }
}
