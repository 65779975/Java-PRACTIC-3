package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введіть перше число: ");
            double num1 = scanner.nextDouble();

            System.out.print("Введіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.next();

            double num2 = 0;
            if (!operation.equals("sqrt")) {
                System.out.print("Введіть друге число: ");
                num2 = scanner.nextDouble();
            }

            double result;
            switch (operation) {
                case "+":
                    result = Calculator.add(num1, num2);
                    System.out.println("Результат: " + num1 + " + " + num2 + " = " + result);
                    break;

                case "-":
                    result = Calculator.subtract(num1, num2);
                    System.out.println("Результат: " + num1 + " - " + num2 + " = " + result);
                    break;

                case "*":
                    result = Calculator.multiply(num1, num2);
                    System.out.println("Результат: " + num1 + " * " + num2 + " = " + result);
                    break;

                case "/":
                    result = Calculator.divide(num1, num2);
                    System.out.println("Результат: " + num1 + " / " + num2 + " = " + result);
                    break;

                case "sqrt":
                    result = Calculator.sqrt(num1);
                    System.out.println("Результат: sqrt(" + num1 + ") = " + result);
                    break;

                default:
                    System.out.println("Невідома операція: " + operation);
                    break;
            }

        } catch (ArithmeticException | InvalidInputException | InputMismatchException e) {
            System.err.println(e.getMessage());

        } catch (Exception e) {
            System.err.println("Виникла помилка: " + e.getMessage());

        } finally {
            scanner.close();
            System.out.println("\n--- Обробка запиту завершена. ---");
        }
    }
}
