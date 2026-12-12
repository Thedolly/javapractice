package org.example.easy;

import java.util.List;
import java.util.stream.Collectors;

public class FlatterListOfList {

    public static void main(String[] args){

         List<List<String>> list = List.of(
                 List.of("gjgj","jhgyti","fhftfu"),
                 List.of("gjgj","jhgyti","fhftfu"),
                 List.of("gjgj","jhgyti","fhftfu")
         );

        List<String> li = list.stream().flatMap(List::stream).collect(Collectors.toList());

        List<String> li1 = list.stream().flatMap(List::parallelStream).collect(Collectors.toList());


        System.out.println(li);

        System.out.println(li1);

    }
}
