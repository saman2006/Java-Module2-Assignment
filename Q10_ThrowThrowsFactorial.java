// Question 10: Demonstrate the use of throw and throws keywords in a program that calculates the factorial of a number. Throw an exception if the input number is negative.

public class Q10_ThrowThrowsFactorial {

    static long factorial(int number) throws Exception {

        if (number < 0) {
            throw new Exception("Factorial is not defined for negative numbers.");
        }

        long factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        return factorial;
    }

    public static void main(String[] args) {

        int number = 5;

        try {

            long result = factorial(number);

            System.out.println("Factorial of " + number + " = " + result);

        } catch (Exception e) {

            System.out.println("Exception: " + e.getMessage());
        }
    }
}
