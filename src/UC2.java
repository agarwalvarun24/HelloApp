
public class UC2 {
 
    public static void main(String[] args) {
 
        // Check if a name argument was provided
        if (args.length == 0) {
            System.out.println("Usage: java HelloUser <your name>");
            System.out.println("Example: java HelloUser Alice");
            return;
        }
 
        // Retrieve the name from the first command-line argument
        String name = args[0];
 
        // Display the personalized greeting
        System.out.println("Hello, " + name + "!");
    }
}
 
 