package edu.unchk.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculatriceTest {

    private final Calculatrice calculatrice = new Calculatrice();

    @Test
    void shouldAddPositiveNumbers() {
        assertEquals(15.0, calculatrice.add(10.0, 5.0));
    }

    @Test
    void shouldAddNegativeAndZeroNumbers() {
        assertEquals(-3.0, calculatrice.add(-3.0, 0.0));
    }

    @Test
    void shouldSubtractNumbers() {
        assertEquals(5.0, calculatrice.subtract(10.0, 5.0));
        assertEquals(-8.0, calculatrice.subtract(-3.0, 5.0));
    }

    @Test
    void shouldMultiplyNumbers() {
        assertEquals(50.0, calculatrice.multiply(10.0, 5.0));
        assertEquals(0.0, calculatrice.multiply(0.0, -5.0));
    }

    @Test
    void shouldDivideNominalNumbers() {
        assertEquals(2.0, calculatrice.divide(10.0, 5.0));
    }

    @Test
    void shouldDivideZeroNumeratorAndNegativeNumbers() {
        assertTrue(Math.abs(calculatrice.divide(0.0, -2.0)) == 0.0);
    }

    @Test
    void shouldThrowExceptionWhenDividingByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculatrice.divide(10.0, 0.0));
        assertThrows(IllegalArgumentException.class,
                () -> calculatrice.divide(10.0, -0.0));
    }

    @Test
    void shouldRejectNonFiniteOperands() {
        assertThrows(IllegalArgumentException.class,
                () -> calculatrice.add(Double.NaN, 1.0));
        assertThrows(IllegalArgumentException.class,
                () -> calculatrice.multiply(Double.POSITIVE_INFINITY, 1.0));
    }

    @Test
    void shouldRejectOverflowingResult() {
        assertThrows(ArithmeticException.class,
                () -> calculatrice.multiply(Double.MAX_VALUE, 2.0));
    }
}
