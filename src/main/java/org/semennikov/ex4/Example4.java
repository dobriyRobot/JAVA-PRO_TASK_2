package org.semennikov.ex4;

import java.util.Comparator;
import java.util.stream.Stream;

public class Example4 {
    public static void main(String[] args) {
        Integer number = Stream.of(5, 2, 10, 9, 4, 3, 10, 1, 13)
                .sorted(Comparator.reverseOrder())
                .skip(2)
                .findFirst()
                .orElseThrow();

        System.out.println(number);
    }
}
