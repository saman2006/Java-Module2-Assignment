// Question 7: Write a program that demonstrates the difference between try-catch and try-catch-finally blocks by dividing two numbers and handling ArithmeticException.

public class Q7_TryCatchFinally {

    public static void main(String[] args) {

        System.out.println("Using try-catch:");

        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("\nUsing try-catch-finally:");

        try {
            int a = 20;
            int b = 0;

            int result = a / b;

            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());

        } finally {
            System.out.println("Finally block always executes.");
        }
    }
}
