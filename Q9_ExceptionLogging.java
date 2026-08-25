// Question 9: Create a custom exception InvalidAgeException that is thrown when a user's age is less than 18. Handle the exception and log the error to a file using java.util.logging.

import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Q9_ExceptionLogging {

    private static final Logger logger =
            Logger.getLogger(Q9_ExceptionLogging.class.getName());

    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Invalid age: User must be 18 or above.");
        }

        System.out.println("User is eligible.");
    }

    public static void main(String[] args) {

        try {
            FileHandler fileHandler =
                    new FileHandler("error.log", true);

            fileHandler.setFormatter(new SimpleFormatter());

            logger.addHandler(fileHandler);

            int age = 16;

            checkAge(age);

            fileHandler.close();

        } catch (InvalidAgeException e) {

            System.out.println("Exception: " + e.getMessage());

            logger.log(Level.SEVERE, "Invalid age exception occurred.", e);

        } catch (Exception e) {

            System.out.println("Logging error: " + e.getMessage());
        }
    }
}
