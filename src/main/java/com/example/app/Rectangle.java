package com.example.app;

public class Rectangle {
    private double width;
    private double height;
    private final double angle = 90.0; // кут завжди 90°

    // Конструктор за замовчуванням
    public Rectangle() {
        this.width = 1;   // можна зробити дефолтне 1
        this.height = 1;
    }

    // Конструктор з параметрами
    public Rectangle(double width, double height) {
        setWidth(width);   // перевірка через сеттер
        setHeight(height);
    }

    // Getters
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getAngle() { return angle; }

    // Setters
    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive");
        }
        this.width = width;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        this.height = height;
    }

    // Методи
    public double calculateArea() { return width * height; }
    public double calculatePerimeter() { return 2 * (width + height); }
    public double getDiagonal() { return Math.sqrt(width*width + height*height); }
}
