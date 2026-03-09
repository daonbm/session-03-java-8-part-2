package com.re.stream_api;

import java.util.Arrays;
import java.util.List;

public class CountExample {

    static void main() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        long count = numbers.stream()
                .filter(n -> n > 3)
                .count();

        System.out.println(count);
    }
}
