package org.semennikov.ex1;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class Example1 {
    public static void main(String[] args) {
        List<String> result = Stream.of(null, "", "ABC", "ABC", "QQ")
                .filter(Objects::nonNull)
                .filter(str -> !str.isBlank())
                .distinct()
                .toList();

        System.out.println(result);
    }
}
