package com.re.stream_api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterExample {
    static void main() {
        List<Integer> numbers1 = Arrays.asList(1,2,3,4,5,6);

        // Without Stream API
        List<Integer> result1 = new ArrayList<>();
        for (Integer n : numbers1) {
            if (n % 2 == 0) {
                result1.add(n);
            }
        }
        System.out.println(result1);

        // With Stream API
        List<Integer> numbers2 = Arrays.asList(1,2,3,4,5,6);

        List<Integer> result2 = numbers2.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println(result2);
    }
}
