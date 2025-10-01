package com.anish.java_streams;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamTerminalOperationDemo {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        // 1. collect
        list.stream().skip(2).collect(Collectors.toList());
        System.out.println(list.stream().skip(1).toList());

        // 2. reduce: combines(accumulate) elements to produce a single result
        Optional<Integer> result = list.stream().reduce((x, y) -> x+y);
        System.out.println(result.get());

        // 3. forEach
        list.stream().forEach(num -> System.out.print(num + " "));
        System.out.println();

        // 4. count
        System.out.println(list.stream().skip(2).count());
        System.out.println(list.stream().count());


        // ----- Short Circuit Terminal Operations ----- //
        // as soon as a match is found terminate the processing on rest of the elements

        // 5. anyMatch, allMatch, noneMatch
        boolean anyEvenNum = list.stream().anyMatch(x -> x%2 == 0);
        boolean allGreaterThanZero = list.stream().allMatch(x -> x > 0);
        boolean noneSmallerThanZero = list.stream().noneMatch(x -> x < 0);
        System.out.println("Any Even : " + anyEvenNum);
        System.out.println("All Greater than 0 : " + allGreaterThanZero);
        System.out.println("None Smaller than 0 : " + noneSmallerThanZero);

        // 6. findFirst, firstAny
        System.out.println(list.stream().findFirst());
        System.out.println(list.stream().findAny().get());

        // 7. toArray()
        System.out.println(Arrays.toString(Stream.of(1, 2, 3, 4).toArray()));

        // 8. min / max
        System.out.println("min : " + Stream.of(1, 2, 3, 4, 5).min(Comparator.naturalOrder()));
        System.out.println("max : " + Stream.of(1, 2, 3, 4, 5).max(Comparator.naturalOrder()));

        // ----- Examples ----- //
        // list of names having length > 3
        List<String> names = Arrays.asList("Ana", "Alice", "Bob", "Charlie", "David", "Ema", "Francis");
        System.out.println(names.stream().filter(name -> name.length() > 3).toList());

        // square the number and sort the list in decreasing order
        List<Integer> nums = Arrays.asList(1, -3, 4, 7, -2);
        System.out.println(nums.stream().map(num -> num*num).sorted((lhs, rhs) -> {
            if(lhs < rhs) return 1;
            if(Objects.equals(rhs, lhs)) return 0;
            return -1;
        }).toList());

        // modulo sum of list values (mod = 10)
        System.out.println(nums.stream().reduce((x, y) -> (x + y + 10) % 10).get());

        // count the occurrence of a character
        String sentence = "Hello, world!!";
        System.out.println(sentence.chars().filter(ch -> ch == 'l').count());

        // count the total occurrence of a character in list of names
        System.out.println(names.stream().map(name -> name.chars().filter(ch -> ch == 'a' || ch == 'A').count()).reduce((x, y) -> x+y));
    }
}
