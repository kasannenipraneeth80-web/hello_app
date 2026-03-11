// HelloApp.java
public class HelloAppUC5 {
    public static void main(String[] args) {
        if (args.length == 0) {
            // Default greeting when no arguments are provided
            System.out.println("Hello, World!");
        } else {
            // Use StringBuilder for efficient string construction
            StringBuilder namesBuilder = new StringBuilder();

            // Enhanced for loop to iterate through all arguments
            for (String name : args) {
                if (namesBuilder.length() > 0) {
                    namesBuilder.append(", ");
                }
                namesBuilder.append(name);
            }

            // Display the final greeting
            System.out.println("Hello, " + namesBuilder.toString() + "!");
        }
    }
}