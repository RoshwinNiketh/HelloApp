/**
 * HelloApp.java - A Java application demonstrating efficient string joining.
 *
 * This is the seventh step in the HelloApp journey (UC7). The application
 * refactors the formatting logic by replacing manual loops and substring 
 * extraction with Java's built-in String.join() method. This provides a 
 * cleaner, more robust way to concatenate multiple command-line arguments 
 * with a specific delimiter, while maintaining the default "World" fallback.
 *
 * @author Developer Name
 * @version 7.0
 */

/**
 * Key Java Concepts Used:
 * 1. String.join() - A built-in utility for joining arrays/collections
 * 2. Code Refactoring - Improving internal code structure without changing behavior
 * 3. Boilerplate Reduction - Writing less code to achieve the same result
 */
public class HelloAppTest {
    public static void main(String[] args) {
        // Evaluate if the arguments array is empty
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Use String.join to automatically combine the array elements
            // separated by a comma and a space. No loops required!
            String allNames = String.join(", ", args);

            // Print the final formatted greeting
            System.out.println("Hello, " + allNames + "!");
        }
    }
}