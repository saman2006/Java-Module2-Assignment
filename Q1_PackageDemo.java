// Question 1: Create a Java package utilities that contains a class MathUtils with a method add(int a, int b) to return the sum of two numbers. Demonstrate the use of this package in another class.

import utilities.MathUtils;

public class Q1_PackageDemo {

    public static void main(String[] args) {

        MathUtils math = new MathUtils();

        int result = math.add(10, 20);

        System.out.println("Sum = " + result);
    }
}
