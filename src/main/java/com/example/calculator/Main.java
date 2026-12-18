package com.example.calculator;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.println("=== Калькулятор ===");
        while (true) {
            System.out.print("\nОберіть операцію (+, -, *, /, sqrt) або 'exit' для виходу: ");
            String operation = scanner.nextLine().trim().toLowerCase();
            if (operation.equals("exit")) {
                System.out.println("Роботу калькулятора завершено.");
                break;
            }

            try {
                double result;
                if (operation.equals("sqrt")) {
                    double a = readDouble(scanner, "Введіть число: ");
                    result = calculator.sqrt(a);
                } else {
                    double a = readDouble(scanner, "Введіть перше число: ");
                    double b = readDouble(scanner, "Введіть друге число: ");
                    result = switch (operation) {
                        case "+" -> calculator.add(a, b);
                        case "-" -> calculator.subtract(a, b);
                        case "*" -> calculator.multiply(a, b);
                        case "/" -> calculator.divide(a, b);
                        default -> throw new InvalidInputException("Невідома операція: " + operation);
                    };
                }
                System.out.println("Результат: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Арифметична помилка: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("Помилка вхідних даних: " + e.getMessage());
            } finally {
                System.out.println("Обробку запиту завершено.");
            }
        }
    }

    public static double parseDouble(String raw) throws InvalidInputException {
        try {
            return Double.parseDouble(raw.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Очікувалося число, але отримано: \"" + raw + "\"", e);
        }
    }

    private static double readDouble(Scanner scanner, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        return parseDouble(scanner.nextLine());
    }
}
