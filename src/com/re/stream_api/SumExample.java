package com.re.stream_api;

import java.util.Arrays;
import java.util.List;

public class SumExample {

    static void main() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(sum);
    }
}
