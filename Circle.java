public class Circle extends Shape {

    private double radius;

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        double result = Math.PI * radius * radius;
        return (double) Math.round(result * 100) /100;

    }

    @Override
    public double calculateCircumference() {
        double result = Math.PI * 2 * radius;
        //just to enhance the output,
        //it will return only two digits after the decimal point
        return (double) Math.round(result * 100) /100;
    }

}
