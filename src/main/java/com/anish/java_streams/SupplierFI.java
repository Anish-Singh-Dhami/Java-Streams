package com.anish.java_streams;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierFI {
    public static void main(String[] args) {
        // Functional Interface, which represent a result on an action, takes nothing and returns a thing.
        Supplier<String> giveHelloWorld = () -> "Hello, World!";
        System.out.println(giveHelloWorld.get());

        Supplier<Integer> return100 = () -> 100;
        Predicate<Integer> checkEven = x -> x%2 == 0;
        Consumer<Integer> consume = x -> System.out.println("Consumed : " + x);
        Function<Integer,Integer> doubleIt = x -> 2*x;

        if(checkEven.test(return100.get())) {
            consume.accept(doubleIt.apply(return100.get()));
        }
    }
}
