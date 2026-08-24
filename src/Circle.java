public class Circle extends Shape{
    private double radius = 1.0;
    private double PI = 3.14;

    public Circle(){}
    public Circle(double radius) {
        this.radius = radius;
    }
    public Circle(String color, boolean filled, double radius){
        super(color, filled);
        this.radius = radius;
    }

    public void setRadius(double radius) {
        if(radius < 0) throw new IllegalArgumentException("Radius must be positive number.");
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea(){
        return PI * (radius * radius);
    }
    public double getPerimeter(){
        return 2 * PI * radius;
    }

    @Override
    public String toString() {
        return "==========================" +
                "\n       Circle info " +
                "\n color: " + getColor() +
                "\n is Filled: " + isFilled() +
                "\n Radius: " + radius +
                "\n Area: " + getArea() +
                "\n Perimeter: " + getPerimeter() +
                "\n==========================";
    }
}
