package com.re.optional;

import java.util.Optional;

public class OptionalExample {

    static void main() {
        // 1. Optional.of() - giá trị chắc chắn không null
        Optional<String> name1 = Optional.of("Dao");
        System.out.println("Optional.of(): " + name1.get());

        // 2. Optional.ofNullable() - giá trị có thể null
        Optional<String> name2 = Optional.ofNullable(null);
        System.out.println("Optional.ofNullable(null): " + name2);

        // 3. isPresent() - kiểm tra có giá trị không
        Optional<String> name3 = Optional.ofNullable("Java");
        if (name3.isPresent()) {
            System.out.println("isPresent(): " + name3.get());
        }

        // 4. ifPresent() - thực thi nếu có giá trị
        Optional<String> name4 = Optional.of("Stream API");
        name4.ifPresent(value -> System.out.println("ifPresent(): " + value));

        // 5. orElse() - giá trị mặc định nếu null
        Optional<String> name5 = Optional.ofNullable(null);
        String result1 = name5.orElse("Default Name");
        System.out.println("orElse(): " + result1);

        // 6. orElseGet() - giá trị mặc định bằng lambda
        Optional<String> name6 = Optional.ofNullable(null);
        String result2 = name6.orElseGet(() -> "Generated Default");
        System.out.println("orElseGet(): " + result2);

        // 7. map() - biến đổi dữ liệu
        Optional<String> name7 = Optional.of("java");
        Optional<String> upperName = name7.map(String::toUpperCase);
        upperName.ifPresent(value -> System.out.println("map(): " + value));

        // 8. empty() - Optional rỗng
        Optional<String> name8 = Optional.empty();
        System.out.println("empty(): " + name8);

        // 9. orElseThrow() - ném exception nếu null
        Optional<String> name9 = Optional.ofNullable("Optional Example");
        String result3 = name9.orElseThrow(() -> new RuntimeException("Value not found"));
        System.out.println("orElseThrow(): " + result3);
    }
}
