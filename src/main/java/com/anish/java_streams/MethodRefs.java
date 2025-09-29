package com.anish.java_streams;

import java.util.function.BiFunction;
import java.util.function.Function;

public class MethodRefs {
    /**
     * Sometimes a lambda expression does nothing but call an existing method.
     * In those cases, it's often clearer to refer to the existing method by name.
     * Thus passing a reference to a method instead of using a lambda expression when defining a functional interface is method reference
     * Types:
     * 1. refers to a static method
     * 2. refers to instance method of an object
     * 3. refers to instance method of an arbitrary object of a particular type
     * 4. refers to a constructor
     */
    static class MathUtils {
        private final int val;
        public MathUtils(int val) {
            this.val = val;
        }

        MathUtils() {
            this.val = 0;
        }

        static int add(int x, int y) {
            return x+y;
        }
        static int sub(int x, int y) {
            return x-y;
        }
        static int mul(int x, int y) {
            return x*y;
        }
        static int div(int x, int y) {
            return x/y;
        }
        int add1(int x, int y) {
            return x+y;
        }
        int compare(MathUtils other) {
            if(this.val > other.val) {
                return 1;
            } else if(this.val < other.val) {
                return -1;
            }
            return 0;
        }
    }

    @FunctionalInterface
    interface MathUtilsFI {
        int operate(int x, int y);
    }

    @FunctionalInterface
    interface MathUtilsCreator {
        MathUtils create(int x);
        default MathUtils create() {
            return new MathUtils();
        }
    }

    public static void main(String[] args) {
        // 1. refers to a static method
        MathUtilsFI op;
        op = (x, y) -> x+y;
        op = MathUtils::mul; // same as above
        System.out.println(op.operate(10, 2));
        op = MathUtils::sub;
        System.out.println(op.operate(10, 2));

        // 2. refers to an instance method of the object.
        MathUtils math = new MathUtils();
        op = math::add1;

        // 3. refers to instance method of an arbitrary object of a particular type
        BiFunction<MathUtils, MathUtils, Integer> methodRef = MathUtils::compare;


        // 4. refers to the constructor.
        MathUtilsCreator  creator = MathUtils::new;
        System.out.println(methodRef.apply(creator.create(), creator.create(20)));
        System.out.println(methodRef.apply(creator.create(100), creator.create(20)));
        System.out.println(methodRef.apply(creator.create(20), creator.create(20)));

    }
}
