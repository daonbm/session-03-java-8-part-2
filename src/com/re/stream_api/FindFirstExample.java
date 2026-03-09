package com.re.stream_api;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstExample {

    static void main() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        Optional<Integer> result = numbers.stream()
                .filter(n -> n > 3)
                .findFirst();

        result.ifPresent(System.out::println);
    }
}
