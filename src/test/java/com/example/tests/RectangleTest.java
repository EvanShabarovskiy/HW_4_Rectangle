package com.example.tests;

import com.example.app.Rectangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RectangleTest {

    // ✅ Позитивні тести

    @Test
    void testConstructorWithValidValues() {
        Rectangle rect = new Rectangle(4, 5);
        assertEquals(4, rect.getWidth());
        assertEquals(5, rect.getHeight());
        assertEquals(90, rect.getAngle());
    }

    @Test
    void testDefaultConstructor() {
        Rectangle rect = new Rectangle();
        assertTrue(rect.getWidth() > 0);
        assertTrue(rect.getHeight() > 0);
        assertEquals(90, rect.getAngle());
    }

    @Test
    void testSettersWithValidValues() {
        Rectangle rect = new Rectangle();
        rect.setWidth(10);
        rect.setHeight(7);
        assertEquals(10, rect.getWidth());
        assertEquals(7, rect.getHeight());
    }

    @Test
    void testCalculateArea() {
        Rectangle rect = new Rectangle(4, 5);
        assertEquals(20, rect.calculateArea(), 0.0001);
    }

    @Test
    void testCalculatePerimeter() {
        Rectangle rect = new Rectangle(4, 5);
        assertEquals(18, rect.calculatePerimeter(), 0.0001);
    }

    @Test
    void testGetDiagonal() {
        Rectangle rect = new Rectangle(3, 4);
        assertEquals(5, rect.getDiagonal(), 0.0001); // 3-4-5 triangle
    }

    // ❌ Негативні тести (встановлення неправильних значень)

    @Test
    void testNegativeWidthThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(-4, 5));
    }

    @Test
    void testZeroWidthThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(0, 5));
    }

    @Test
    void testNegativeHeightThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(4, -5));
    }

    @Test
    void testZeroHeightThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(4, 0));
    }

    @Test
    void testSetWidthNegativeThrowsException() {
        Rectangle rect = new Rectangle(4, 5);
        assertThrows(IllegalArgumentException.class, () -> rect.setWidth(-3));
    }

    @Test
    void testSetHeightZeroThrowsException() {
        Rectangle rect = new Rectangle(4, 5);
        assertThrows(IllegalArgumentException.class, () -> rect.setHeight(0));
    }
}

