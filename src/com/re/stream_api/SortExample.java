package com.re.stream_api;

import java.util.Arrays;
import java.util.List;

public class SortExample {

    static void main() {
        List<String> names = Arrays.asList("Nam", "An", "Binh", "Dung");

        names.stream()
                .sorted()
                .forEach(System.out::println);
    }
}
