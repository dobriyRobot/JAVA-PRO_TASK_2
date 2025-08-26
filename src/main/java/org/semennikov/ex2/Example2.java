package org.semennikov.ex2;

import java.util.stream.Stream;

public class Example2 {
    public static void main(String[] args) {
        long count = Stream.of("ABC", "CDE", "EE")
                .flatMap(str -> str.chars().mapToObj(i -> (char) i))
                .distinct()
                .count();

        System.out.println(count);
    }
}
