package org.example.easy;

import java.util.List;
import java.util.stream.Collectors;

public class JoinAllStringInSingle {

    public static void main(String[] args){

        List<String> list = List.of("Agra","Somnath","Nageshwar","Dwarka");

      String result = list.stream().collect(Collectors.joining());

      System.out.println(result);
    }
}
