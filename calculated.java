import java.util.Scanner;

public class SimpleCalculator {

    public static void calculator() {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Simple Calculator ===");
        System.out.println("Operations: +, -, *, /");
        System.out.println("Type 'quit' to exit\n");

        while (true) {

            // Get first number
            System.out.print("Enter first number: ");
            String num1Input = sc.next();

            if (num1Input.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye!");
                break;
            }

            // Get second number
            System.out.print("Enter second number: ");
            String num2Input = sc.next();

            if (num2Input.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye!");
                break;
            }

            // Validate numeric input
            double num1, num2;

            try {
                num1 = Double.parseDouble(num1Input);
                num2 = Double.parseDouble(num2Input);
            } 
            catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values.\n");
                continue;
            }

            // Get operation
            System.out.print("Enter operation (+, -, *, /): ");
            String operation = sc.next().trim();

            // Perform calculation
            if (operation.equals("+")) {

                double result = num1 + num2;
                System.out.println("Result: " + num1 + " + " + num2 + " = " + result + "\n");

            } 
            else if (operation.equals("-")) {

                double result = num1 - num2;
                System.out.println("Result: " + num1 + " - " + num2 + " = " + result + "\n");

            } 
            else if (operation.equals("*")) {

                double result = num1 * num2;
                System.out.println("Result: " + num1 + " * " + num2 + " = " + result + "\n");

            } 
            else if (operation.equals("/")) {

                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.\n");
                } 
                else {
                    double result = num1 / num2;
                    System.out.println("Result: " + num1 + " / " + num2 + " = " + result + "\n");
                }

            } 
            else {
                System.out.println("Unknown operation. Please use +, -, *, or /.\n");
            }
        }

        sc.close();
    }

    public static void main(String[] args) {
        calculator();
    }
}
