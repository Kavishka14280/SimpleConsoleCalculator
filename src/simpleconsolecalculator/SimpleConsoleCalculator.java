package simpleconsolecalculator;

import java.util.Scanner;

public class SimpleConsoleCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter The First number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Enter the operator (+, -, *, /):");
        char operator = scanner.next().charAt(0);

        System.out.println("Enter the second number: ");
        double num2 = scanner.nextDouble();

        double result;

        switch (operator) {
            case '+':
                result = add(num1, num2);
                System.out.println("Result" + num1 + "+" + num2 + "=" + result);
                break;

            case '-':
                result = subtract(num1, num2);
                System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
                break;

            case '*':
                result = multiply(num1, num2);
                System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
                break;

            case '/':
                result = divide(num1, num2);
                if (result != Double.NaN) {
                    System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
                }
                break;

            default:
                System.out.println("Error: Invalid operator. Please use +, -, *, or /.");
                break;
        }
            scanner.close();
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");

        }
        return a / b;
    }

}
