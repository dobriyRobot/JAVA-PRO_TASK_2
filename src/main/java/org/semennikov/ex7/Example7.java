package org.semennikov.ex7;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Example7 {
    public static void main(String[] args) {
        String string = "The! quick brown fox, jumps over the lazy dog and runs into' the; dark forest";

        Map<Integer, List<String>> collect = Arrays.stream(string.split("\\s+"))
                .map(str -> str.replaceAll("[^a-zA-Z]", ""))
                .map(String::toLowerCase)
                .collect(Collectors.groupingBy(String::length));

        collect.forEach((integer, strings) -> System.out.println(integer + " : " + strings));
    }
}
