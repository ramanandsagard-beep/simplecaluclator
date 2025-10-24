import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Simple Calculator ===");

        // Input first number
        System.out.print("Enter first number: ");
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid input! Enter a valid number: ");
            sc.next(); // clear invalid input
        }
        double num1 = sc.nextDouble();

        // Input operator
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        // Input second number
        System.out.print("Enter second number: ");
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid input! Enter a valid number: ");
            sc.next();
        }
        double num2 = sc.nextDouble();

        double result;

        switch (op) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("❌ Error: Division by zero is not allowed!");
                    sc.close();
                    return;
                }
                break;

            default:
                System.out.println("❌ Invalid operator! Please use +, -, *, or /.");
                sc.close();
                return;
        }

        System.out.println("✅ Result: " + result);
        sc.close();
    }
}
