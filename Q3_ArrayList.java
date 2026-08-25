// Question 3: Write a program to import classes from java.util and use ArrayList to store and display a list of integers.

import java.util.ArrayList;

public class Q3_ArrayList {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("List of integers:");

        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
