package com.springrest;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @org.junit.jupiter.api.Test
    void add() {
        double result = Calculator.add(1.0,2.0);
        assertEquals(3.0, result,"1 + 2 should equal 3");
    }

    @org.junit.jupiter.api.Test
    void substract() {
        double result = Calculator.substract(1.0,2.0);
        assertEquals(-1.0, result,"1 - 2 should equal 3");
    }

    @org.junit.jupiter.api.Test
    void multiply() {
        double result = Calculator.multiply(1.0,2.0);
        assertEquals(2.0, result,"1 * 2 should equal 3");
    }

    @org.junit.jupiter.api.Test
    void divide() {
        double result = Calculator.divide(1.0,2.0);
        assertEquals(3.0, result,"1/2 should equal 3");
    }
}