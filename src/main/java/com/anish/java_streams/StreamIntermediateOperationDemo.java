package com.anish.java_streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamIntermediateOperationDemo {
    public static void main(String[] args) {
        // Intermediate operations transform / convert a stream into another stream
        // These operation are lazy in nature, won't transform the stream until a terminal operation is invoked upon them.
        List<String> list = Arrays.asList("Anish", "Amit", "Asta", "Bhumik", "Bharat", "Manish", "Shyam", "Zenos", "Amit");

        // 1. Filter : takes predicate
        Stream<String> filteredListStream = list.stream().filter(name -> name.startsWith("A")); // wont invoke the filter method.
        System.out.println(filteredListStream.count()); // now it'll be invoked.

        // 2. Map : takes function
        Stream<String> mappedListStream = list.stream().map(String::toUpperCase);

        // 3. Sorted
        Stream<String> sortedStream = list.stream().sorted();
        Stream<String> customSortedStream = list.stream().sorted((lhs, rhs) -> lhs.length() - rhs.length());

        // 4. Distinct
        Stream<String> distinctStream = list.stream().distinct();
        Stream<String> distinctFilteredStream = list.stream().filter(name -> name.startsWith("A")).distinct(); // stil won't execute as it's an intermediate operation.

        // 5. Limit (limits the size of stream)
        Stream<Integer> limitedStream = Stream.iterate(1, prev -> prev + 1).limit(100);
        System.out.println(limitedStream.count());

        // 6. Skip (skip from begin)
        Stream<Integer> skippedStream = Stream.iterate(1, x->x+1).skip(10).limit(20);
        System.out.println(skippedStream.toList());

        // 7. Peek (performs action on each element as it's consumed.
        Stream.iterate(1, x->x+1).skip(10).limit(5).peek(System.out::println); // won't perform any-thing
        System.out.println(Stream.iterate(1, x->x+1).skip(10).limit(5).peek(System.out::println).count());
    }
}
