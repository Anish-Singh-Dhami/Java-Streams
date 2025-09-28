package com.anish.java_streams;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
        // Predicate : A functional interface with a boolean valued function
        // Holds a condition (functional programming)
        Predicate<Integer> isEven = x -> x%2 == 0;
        System.out.println(isEven.test(10));
        Predicate<String> isWordStartsWithA = s -> s.toLowerCase().startsWith("a");
        System.out.println(isWordStartsWithA.test("Anish"));
        Predicate<String> isWordEndsWithH = s -> s.toLowerCase().endsWith("h");
        Predicate<String> and = isWordStartsWithA.and(isWordEndsWithH);
        System.out.println(and.test("Manish"));
        // --------- BiPredicate -------- //
        BiPredicate<Integer, String> isEvenAndStartWithA = (x, s) -> {
            return x % 2 == 0 && s.toLowerCase().startsWith("a");
        };
        System.out.println("BiPredicate : " + isEvenAndStartWithA.test(11, "Anish"));
    }
}
