import java.util.List;

public class Main {
    static abstract class Shape {
        abstract double area();

        public String toString() {
            return String.format("%s with area %.2f", getClass().getSimpleName(), area());
        }
    }

    static class Circle extends Shape {
        private final double radius;
        Circle(double radius) { this.radius = radius; }
        double area() { return Math.PI * radius * radius; }
    }

    static class Rectangle extends Shape {
        private final double width, height;
        Rectangle(double width, double height) { this.width = width; this.height = height; }
        double area() { return width * height; }
    }

    public static void main(String[] args) {
        for (Shape s : List.of(new Circle(2), new Rectangle(3, 4))) {
            System.out.println(s);
        }
    }
}
