package com.re.stream_api.combination;

import java.util.Arrays;
import java.util.List;

public class StudentApp {

    static void main() {
        List<Student> students = Arrays.asList(
                new Student("An", 8),
                new Student("Binh", 6),
                new Student("Cuong", 9)
        );

        students.stream()
                .filter(s -> s.getScore() > 7)
                .map(Student::getName)
                .forEach(System.out::println);
    }
}
