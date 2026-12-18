// Open for extension, closed for modification.
// BAD: Every time you add a new shape, you must modify this calculator class!
class AreaCalculator {
    public double calculateArea(Object shape) {
        if (shape instanceof Circle) { return 3.14 * 10 * 10; }
        else if (shape instanceof Square) { return 5 * 5; }
        // You have to keep editing this class for every new shape!
        return 0;
    }
}

// GOOD: Use an interface. Add new shapes without touching existing code.
interface Shape {
    double calculateArea();
}

class Circle implements Shape {
    public double calculateArea() { return 3.14 * 10 * 10; }
}

class Square implements Shape {
    public double calculateArea() { return 5 * 5; }
}

class AreaCalculator {
    public double calculateArea(Shape shape) {
        return shape.calculateArea(); // Works for ANY shape automatically!
    }
}