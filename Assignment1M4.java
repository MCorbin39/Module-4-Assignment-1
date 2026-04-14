import java.io.File;
import java.util.Scanner;
import java.util.Stack;

public class Exercise20_11 {

    public static void main(String[] args) {
        // Check command-line argument
        if (args.length != 1) {
            System.out.println("Usage: java Exercise20_11 filename");
            System.exit(1);
        }

        String filename = args[0];

        try {
            File file = new File(filename);
            Scanner input = new Scanner(file);

            Stack<Character> stack = new Stack<>();

            while (input.hasNext()) {
                String line = input.nextLine();

                for (int i = 0; i < line.length(); i++) {
                    char ch = line.charAt(i);

                    // Push opening symbols
                    if (ch == '(' || ch == '{' || ch == '[') {
                        stack.push(ch);
                    }

                    // Handle closing symbols
                    else if (ch == ')' || ch == '}' || ch == ']') {
                        if (stack.isEmpty()) {
                            System.out.println("Incorrect grouping pairs");
                            return;
                        }

                        char top = stack.pop();

                        if (!matches(top, ch)) {
                            System.out.println("Incorrect grouping pairs");
                            return;
                        }
                    }
                }
            }

            input.close();

            // Final check
            if (stack.isEmpty()) {
                System.out.println("Correct grouping pairs");
            } else {
                System.out.println("Incorrect grouping pairs");
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Helper method to check matching pairs
    public static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}