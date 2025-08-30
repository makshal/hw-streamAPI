package main;

import java.util.function.*;

public class Calculator {
    static Supplier<Calculator> instance = Calculator::new;

    BinaryOperator<Integer> plus = (x, y) -> x + y;
    BinaryOperator<Integer> minus = (x, y) -> x - y;
    BinaryOperator<Integer> multiply = (x, y) -> x * y;
    /*
    BinaryOperator<Integer> devide = (x, y) -> x / y;
    1. Ошибка возникает при попытке деления на 0.
    2. В принципе можно использовать Double в примере, тогда деление на 0 будет работать,
    напишем просто как ошибку. Ниже пример.
     */

    BinaryOperator<Integer> devide = (x, y) -> {
        if (y == 0) {
            throw new ArithmeticException("В данном примере происходит деление на 0, следует изменить значения");
        } else {
            return y;
        }
    };

    UnaryOperator<Integer> pow = x -> x * x;
    UnaryOperator<Integer> abs = x -> x > 0 ? x : x * -1;

    Predicate<Integer> isPositive = x -> x > 0;

    Consumer<Integer> println = System.out::println;

}
