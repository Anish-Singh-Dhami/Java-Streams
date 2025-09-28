package com.anish.java_streams;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class FunctionFI {
    public static void main(String[] args) {

        // functional interface, represent which represent an operation that accepts single argument and return the result.
        Function<Integer, Integer> doubleIt = x -> {
            System.out.println("applying 1st op...");
            return 2 * x;
        };
        Function<Integer, Integer> trippleIt = x -> {
            System.out.println("applying 2nd op...");
            return 3 * x;
        };
        System.out.println(doubleIt.apply(100));
        System.out.println(doubleIt.andThen(trippleIt).apply(20));
        System.out.println(doubleIt.compose(trippleIt).apply(20));

        //------------ UnaryOperator ----------------//
        UnaryOperator<Integer> squareIt = x -> x*x;
        System.out.println("Squared Value : " + squareIt.apply(100));

        // ----------- BinaryOperator ------------- //
        BinaryOperator<Integer> sumTwoNums = (x, y) -> x+y;
        System.out.println("Sum of two values : " + sumTwoNums.apply(10, 20));

        //------------------------------------------//
        // static method, which returns a function which returns its input argument
        Function<Integer, Integer> identity = Function.identity();
        System.out.println(identity.apply(10));

        // --------------------------------------- //
        BiFunction<String, String, Integer> stringLength = (s1, s2) -> {
            return s1.length() + s2.length();
        };
        System.out.println("Combined String length : " + stringLength.apply("Anish", "Singh"));

    }
}
