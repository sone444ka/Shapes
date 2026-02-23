package app;

public class Main {

    public static double totalArea(Shape[] shapes) {
        double sum = 0;

        for (Shape s : shapes) {
            sum += s.getArea();
        }

        return sum;
    }

    public static void main(String[] args) {

        Shape[] shapes = new Shape[] {
                new Circle(3),
                new Triangle(4, 5),
                new Square(2),
                new Circle(1.5)
        };

        double sum = totalArea(shapes);

        System.out.printf("Total area of all shapes: %.2f\n", sum);
    }
}