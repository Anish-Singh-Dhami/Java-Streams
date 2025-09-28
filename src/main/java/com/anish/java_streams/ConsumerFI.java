package com.anish.java_streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ConsumerFI {
    public static void main(String[] args) {
        // Functional Interface, which representb     an operation / method that accepts single argument and return nothing.
        Consumer<Integer> consumer = x -> System.out.println("Consume : " + x);
        consumer.accept(5);

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        Consumer<List<Integer>> printList = arr -> {
            for(int ai : arr) {
                System.out.print(ai + " ");
            }
            System.out.println();
        };
        printList.accept(list);

        BiConsumer<Integer, String> biConsumer = (x, s) -> {
            System.out.println("Bi-Consumed : " + x + " " + s);
        };
        biConsumer.accept(10, "Anish");
    }
}
