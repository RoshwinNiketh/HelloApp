/**
 * HelloApp.java - A Java application that formats multiple names into a 
 * single greeting.
 *
 * This is the sixth step in the HelloApp journey (UC6). The application
 * constructs a single string from multiple command-line arguments. It uses
 * an enhanced for-loop to concatenate names with a comma delimiter, and 
 * then utilizes the String.substring() method to cleanly remove the trailing 
 * comma before displaying the final personalized greeting.
 *
 * @author Developer Name
 * @version 6.0
 */

/**
 * Key Java Concepts Used:
 * 1. String Concatenation - Building a larger string piece by piece
 * 2. String.substring() - Extracting specific portions of text
 * 3. String.length() - Determining the exact size of a string dynamically
 * 4. Enhanced For-Loop - Iterating through the arguments array
 */
public class HelloAppTest {
    public static void main(String[] args) {
        // Evaluate if the arguments array is empty
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Variable to hold all the names combined
            String allNames = "";

            // Loop through each name and add it to the string with a comma and space
            for (String name : args) {
                allNames = allNames + name + ", ";
            }

            // Remove the last two characters (the extra ", ")
            // We take a substring from the very beginning (index 0) 
            // up to the total length minus 2 characters.
            allNames = allNames.substring(0, allNames.length() - 2);

            // Print the final formatted greeting
            System.out.println("Hello, " + allNames + "!");
        }
    }
}