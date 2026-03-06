import java.util.Scanner;

public class Calc_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1, num2, result = 0;
        int operator;
        boolean valid = true;

        System.out.println("Simple Java Calculator");
        System.out.println("Choose an operation:");
        System.out.println("1 - Addition (+)");
        System.out.println("2 - Subtraction (-)");
        System.out.println("3 - Multiplication (*)");
        System.out.println("4 - Division (/)");

        System.out.print("Enter operation choice (1-4): ");
        operator = scanner.nextInt();

        System.out.print("Enter first number: ");
        num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        num2 = scanner.nextDouble();

        switch (operator) {
            case 1:
                result = num1 + num2;
                break;
            case 2:
                result = num1 - num2;
                break;
            case 3:
                result = num1 * num2;
                break;
            case 4:
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                    valid = false;
                }
                break;
            default:
                System.out.println("Error: Invalid operation choice entered.");
                valid = false;
        }
        if (valid) {
            System.out.println("Result: " + result);
        }
        scanner.close();
    }
}
