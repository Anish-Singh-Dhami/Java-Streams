package com.anish.java_streams;

public class LambdaExpression {

    /**
     * Traditional way to work with an interface, by implementing it by some class.
     * Lambda expression are anonymous function (no name, return type and access modifier)
     * After Java-8, for functional interface (interface with only one abstract method, excluding default and static methods)
     * we can use lambda expression which reduces the lines of code, and facilitates functional programming.
     * A functional interface reference can hold a lambda expression.
     */
    @FunctionalInterface
    interface MathOperations {
        public int operate(int a, int b);
    }

    public static void main(String[] args) {
        MathOperations sumOperation = (int a, int b) -> {
            return a + b;
        };
        MathOperations subOperation = (a, b) -> a-b;
        MathOperations mulOperation = (a, b) -> a*b;
        MathOperations divOperation = (a, b) -> a/b;
        int a = 10, b = 2;
        System.out.println("Sum : " + sumOperation.operate(a, b));
        System.out.println("Sub : " + subOperation.operate(a, b));
        System.out.println("Mul : " + mulOperation.operate(a, b));
        System.out.println("Div : " + divOperation.operate(a, b));

    }
}
