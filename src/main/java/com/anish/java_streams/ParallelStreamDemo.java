package com.anish.java_streams;

import java.util.List;
import java.util.stream.Stream;

public class ParallelStreamDemo {
    /**
     * It enables parallel processing over each element of the stream.
     * Allowing multiple threads to process different parts of the stream simultaneously.
     */
    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();
        List<Integer> list = Stream.iterate(1, x->x+1).limit(200000).toList();
        List<Long> sequentialfactorialList = list.stream().map(ParallelStreamDemo::factorial).toList();
        long endTime = System.currentTimeMillis();
        System.out.println("Time Taken with sequential stream: " + (endTime-startTime) + "ms");

        startTime = System.currentTimeMillis();
        List<Long> parallelFactorialList = list.parallelStream().map(ParallelStreamDemo::factorial).toList();
        endTime = System.currentTimeMillis();
        System.out.println("Time Taken with parallel stream: " + (endTime-startTime) + "ms");

        // Sequential took ~14sec v/s parallel stream took ~1sec
    }
    public static Long factorial(int n) {
        long res = 1;
        for(int i = 2; i <= n; i++) {
            res *= i;
        }
        return res;
    }
}
