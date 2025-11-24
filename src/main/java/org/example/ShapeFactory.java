package org.example;

public class ShapeFactory {

    public Shape createShape(String type) {

        return switch (type.toLowerCase()) {
            case "square" -> new Square();
            case "circle" -> new Circle();
            case "triangle" -> new Triangle();

            default -> null;
        };
    }
}
