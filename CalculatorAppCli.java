package Capstone;

import java.util.Scanner;

public class CalculatorAppCli {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter your first number: ");
        double num1 = in.nextDouble();

        System.out.print("Enter the operator (+, -, *, /, %): ");
        char operator = in.next().charAt(0);

        System.out.print("Enter your second number: ");
        double num2 = in.nextDouble();

        double result;

        switch (operator) {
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
                if (num2 == 0) {
                    System.out.println("Error: Division by zero");
                    return;
                }
                result = num1 / num2;
                break;
            case '%':
                result = num1 % num2;
                break;
            default:
                System.out.println("Invalid operator");
                return;
        }

        System.out.println("Result: " + result);
        in.close();
    }
}

