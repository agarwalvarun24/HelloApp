public class UC4 {

    public static void main(String[] args) {

        // If no names provided, default to "World"
        if (args.length == 0) {
            System.out.println("Hello,Nishi!");
            return;
        }

        // Loop through all provided names and greet each one
        for (String name : args) {
            System.out.println("Hello, " + name + "!");
        }
    }
}