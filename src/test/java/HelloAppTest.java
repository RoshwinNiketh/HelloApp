/**
 * HelloApp.java - A Java application that greets multiple users or
 * defaults to "World".
 *
 * This is the fourth step in the HelloApp journey (UC4). The application
 * now handles multiple command-line arguments using a loop. It iterates
 * through the provided arguments and prints a personalized greeting for
 * each one. If no arguments are provided, it falls back to the default
 * "Hello, World!" message.
 *
 * @author Developer Name
 * @version 4.0
 */

/**
 * Key Java Concepts Used:
 * 1. Conditional Logic - Checking if the array is empty to handle defaults
 * 2. Array Iteration - Processing multiple elements in an array
 * 3. Enhanced For-Loop - Executing code repeatedly for each item dynamically
 * 4. DRY Principle - Reusing the print logic effectively
 */
public class HelloAppTest {
    public static void main(String[] args) {
        // Check if the user provided no arguments
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Iterate through every name provided in the arguments array
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }
        }
    }
}