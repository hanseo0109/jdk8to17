package me.lecture.functional_interface;

import java.util.function.*;

public class FunctionalInterface {
    public static void main(String[] args) {

        Plus10 plus = new Plus10();
        System.out.println("plus = " + plus.apply(1));

        Function<Integer, Integer> plus10 = (i) -> i + 10;
        Function<Integer, Integer> multiply2 = (i) -> i * 2;

        Function<Integer, Integer> multiply2AndPlus10ToCompose = plus10.compose(multiply2);
        System.out.println("multiply2AndPlus10.apply(2) = " + multiply2AndPlus10ToCompose.apply(2));

        Function<Integer, Integer> multiply2AndPlus10AndThen = plus10.andThen(multiply2);
        System.out.println("multiply2AndPlus10AndThen.apply(2) = " + multiply2AndPlus10AndThen.apply(2));

        Consumer<Integer> printT = (i) -> System.out.println("i = " + i);
        printT.accept(10);

        Supplier<Integer> get10 = () -> 10;
        System.out.println("get10 = " + get10.get());

        // boolean으로 결과물 도출
        Predicate<String> startsWithHs = (s) -> s.startsWith("HS");
        System.out.println("startsWithHs.test(\"HS\") = " + startsWithHs.test("HS"));
        Predicate<Integer> isOdd = (i) -> i % 2 == 0;
        System.out.println("isOdd.test(2) = " + isOdd.test(2));

        UnaryOperator<Integer> plus10plus = (i) -> i + 10;
        UnaryOperator<Integer> multiply = (i) -> i * 2;
        System.out.println("plus10plus.apply(10) = " + plus10plus.apply(10));
        System.out.println("multiply.apply(2) = " + multiply.apply(2));
    }
}