package com.esih.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {
    @Test
    void addReturnsTheSum() {
        assertEquals(5, new Calculator().add(2, 3));
    }
}