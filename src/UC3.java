/**
 * Use Case 3 (UC3): Display Personalized Greeting with Default
 *
 * Accepts a user's name as a command-line argument.
 * If no name is provided, defaults to "World".
 *
 * Usage:
 *   java HelloDefault Alice  →  Hello, Alice!
 *   java HelloDefault        →  Hello, World!
 */
public class UC3 {

    public static void main(String[] args) {

        // If name is provided use it, otherwise default to "World"
        String name = (args.length > 0) ? args[0] : "World";

        // Display the personalized greeting
        System.out.println("Hello, " + name + "!");
    }
}
