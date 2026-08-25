// Question 5: Write a Java program to sort a list of strings in descending order using a lambda expression.

import java.util.ArrayList;
import java.util.List;

public class Q5_LambdaSorting {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Saman");
        names.add("Zara");
        names.add("Ayesha");
        names.add("Rahul");
        names.add("Mohit");

        System.out.println("Original list:");
        System.out.println(names);

        names.sort((a, b) -> b.compareTo(a));

        System.out.println("List in descending order:");
        System.out.println(names);
    }
}
