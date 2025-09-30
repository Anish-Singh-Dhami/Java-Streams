package com.anish.java_streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamCreationDemo {
    /**
     * Introduces in Java-8
     * Process the collection on Data in a functional and declarative manner.
     * Improves readability by embracing functional programming
     * Even support parallelism.
     */
    public static void main(String[] args) {
        // Source, intermediate operations & terminal operation
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        // Count even numbers :
        // 1. Traditional way :
        int count = 0;
        for(int num : numbers) {
            if(num % 2 == 0) {
                count++;
            }
        }
        System.out.println(count);
        // 2. Streams :
        System.out.println(numbers.stream().filter(x -> x%2 == 0).count());

        // --------- Creating Stream ------------ //
        // 1. From collection
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);
        Stream<Integer> stream = list.stream();

        // 2. Stream.of()
        Stream.of("a", "b", "c");

        // 3. Infinite streams
        Stream.generate(() -> 1);
        Stream.iterate(0, x -> x+1);
    }
}
