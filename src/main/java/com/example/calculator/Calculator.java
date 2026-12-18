package com.example.calculator;

public class Calculator {

    public double add(double a, double b) throws InvalidInputException {
        validateNumbers(a, b);
        return a + b;
    }

    public double subtract(double a, double b) throws InvalidInputException {
        validateNumbers(a, b);
        return a - b;
    }

    public double multiply(double a, double b) throws InvalidInputException {
        validateNumbers(a, b);
        return a * b;
    }

    public double divide(double a, double b) throws InvalidInputException {
        validateNumbers(a, b);
        if (b == 0.0) {
            throw new ArithmeticException("Помилка: ділення на нуль неможливе.");
        }
        return a / b;
    }

    public double sqrt(double a) throws InvalidInputException {
        validateNumbers(a);
        if (a < 0) {
            throw new InvalidInputException("Неможливо обчислити квадратний корінь із від'ємного числа: " + a);
        }
        return Math.sqrt(a);
    }

    private void validateNumbers(double... values) throws InvalidInputException {
        for (double value : values) {
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                throw new InvalidInputException("Некоректне числове значення: " + value);
            }
        }
    }
}
