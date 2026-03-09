package com.re.stream_api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapExample {

    static void main() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        List<Integer> result = numbers.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
