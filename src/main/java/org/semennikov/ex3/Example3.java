package org.semennikov.ex3;

import java.util.Comparator;
import java.util.stream.Stream;

public class Example3 {
    public static void main(String[] args) {
        String maxLengthString = Stream.of("ABC", "CDEF", "EE")
                .max(Comparator.comparingInt(String::length))
                .orElseThrow();

        System.out.println(maxLengthString);
    }
}
