/**
 * HelloApp.java - A Java application demonstrating the enhanced for-loop.
 *
 * This is the fifth step in the HelloApp journey (UC5). The application
 * processes zero or more command-line arguments. It specifically utilizes
 * an enhanced for-loop (for-each) to iterate through the arguments array safely
 * and cleanly, printing a personalized greeting for each. It maintains the
 * default "Hello, World!" behavior when no arguments are provided.
 *
 * @author Developer Name
 * @version 5.0
 */

/**
 * Key Java Concepts Used:
 * 1. Enhanced For-Loop (For-Each) - Clean syntax for array iteration
 * 2. Conditional Logic - Safeguarding against empty input arrays
 * 3. Scope - Understanding that the 'name' variable only exists inside the loop
 */
public class HelloAppTest {
    public static void main(String[] args) {
        // Evaluate if the arguments array is empty
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Use the enhanced for-loop to process each element
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }
        }
    }
}