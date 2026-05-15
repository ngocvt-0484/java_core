class Shape {
    protected double width;
    protected double height;

    public Shape(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public void showInfo() {
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
    }
}

class Rectangle extends Shape {
    public Rectangle(double width, double height) {
        super(width, height);
    }
    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super(radius, radius);
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {

        return 2 * Math.PI * radius;
    }
}

public class Practice_1 {
    static void main(String[] args) {
        Rectangle rect = new Rectangle(3, 4);
        Circle circle = new Circle(5);

        System.out.println("=======Rectangle info=========");
        rect.showInfo();
        System.out.println("Area: " + rect.getArea());
        System.out.println("Perimeter: " + rect.getPerimeter());

        System.out.println("===========Circle info=========");
        System.out.println("Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());

    }
}
