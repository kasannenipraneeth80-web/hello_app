// HelloApp.java
public class HelloAppUC4 {
    public static void main(String[] args) {
        // Check if arguments are provided
        if (args.length > 0) {
            // Join all names with commas
            String names = String.join(", ", args);
            System.out.println("Hello, " + names + "!");
        } else {
            // Default message if no arguments are given
            System.out.println("Hello, World!");
        }
    }
}