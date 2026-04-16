public class Main {
    public static void main(String[] args) {

        System.out.println("---Circle---");

        Circle c1 = new Circle(5);
        System.out.println("Circle Area: " + c1.calculateArea());
        System.out.println("Circle Circumference: " + c1.calculateCircumference());

        System.out.println("---Rectangle---");

        Rectangle r1 = new Rectangle(10, 5);
        System.out.println("Rectangle Area: " + r1.calculateArea());
        System.out.println("Rectangle Circumference: " + r1.calculateCircumference());

        System.out.println("---Triangle---");

        Triangle s1 = new Triangle(7, 30);
        System.out.println("Triangle Area: " + s1.calculateArea());
        System.out.println("Triangle equilateral Perimeter: " + s1.calculateCircumference());
    }
}