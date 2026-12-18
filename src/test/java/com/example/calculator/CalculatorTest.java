package com.example.calculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testBasicOperations() throws InvalidInputException {
        Assertions.assertEquals(7.5, calculator.add(5.0, 2.5), 0.0001);
        Assertions.assertEquals(2.5, calculator.subtract(5.0, 2.5), 0.0001);
        Assertions.assertEquals(12.5, calculator.multiply(5.0, 2.5), 0.0001);
        Assertions.assertEquals(2.0, calculator.divide(5.0, 2.5), 0.0001);
        Assertions.assertEquals(4.0, calculator.sqrt(16.0), 0.0001);
    }

    @Test
    void testDivideByZeroThrowsArithmeticException() {
        ArithmeticException ex = Assertions.assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10.0, 0.0)
        );
        Assertions.assertTrue(ex.getMessage().contains("нуль"));
    }

    @Test
    void testSqrtNegativeThrowsInvalidInputException() {
        InvalidInputException ex = Assertions.assertThrows(
                InvalidInputException.class,
                () -> calculator.sqrt(-9.0)
        );
        Assertions.assertTrue(ex.getMessage().contains("від'ємного"));
    }

    @Test
    void testNaNInputThrowsInvalidInputException() {
        Assertions.assertThrows(
                InvalidInputException.class,
                () -> calculator.add(Double.NaN, 1.0)
        );
    }

    @Test
    void testInvalidStringInputThrowsInvalidInputException() {
        Assertions.assertThrows(
                InvalidInputException.class,
                () -> Main.parseDouble("abc")
        );
    }
}
