package org.semennikov.ex8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Example8 {
    public static void main(String[] args) {
        List<String> strings = List.of("The! quick brown fox, jumps over the lazy dog and runs into' the; dark forest", "Wolf");

        strings.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split("\\s+")))
                .map(str -> str.replaceAll("[^a-zA-Z]", ""))
                .collect(Collectors.groupingBy(String::length))
                .entrySet().stream()
                .max(Map.Entry.comparingByKey())
                .map(Map.Entry::getValue)
                .ifPresent(System.out::println);
    }
}
