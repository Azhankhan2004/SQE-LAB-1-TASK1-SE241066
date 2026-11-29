package com.sqe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    // ---------- add ----------
    @Test
    void addTwoPositiveNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void addTwoNegativeNumbers() {
        assertEquals(-7, calc.add(-3, -4));
    }

    // ---------- subtract ----------
    @Test
    void subtractPositiveNumbers() {
        assertEquals(6, calc.subtract(10, 4));
    }

    @Test
    void subtractGivesNegativeResult() {
        assertEquals(-5, calc.subtract(3, 8));
    }

    // ---------- multiply ----------
    @Test
    void multiplyPositiveNumbers() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void multiplyNegativeByPositive() {
        assertEquals(-15, calc.multiply(-5, 3));
    }

    @Test
    void multiplyByZero() {
        assertEquals(0, calc.multiply(9, 0));
    }

    // ---------- divide ----------
    @Test
    void dividePositiveNumbers() {
        assertEquals(5.0, calc.divide(10, 2));
    }

    @Test
    void divideNegativeNumber() {
        assertEquals(-4.0, calc.divide(-8, 2));
    }

    @Test
    void divideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> calc.divide(5, 0));
    }
}
