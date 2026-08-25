// Question 6: Implement a method reference in a program to find the square of a number using a static method.

import java.util.function.Function;

public class Q6_MethodReference {

    static int square(int number) {
        return number * number;
    }

    public static void main(String[] args) {

        Function<Integer, Integer> squareFunction = Q6_MethodReference::square;

        int number = 7;

        System.out.println("Number: " + number);
        System.out.println("Square: " + squareFunction.apply(number));
    }
}
