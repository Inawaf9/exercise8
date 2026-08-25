public class Rectangle extends Shape{
    private double width = 1.0;
    private double length = 1.0;

    public Rectangle() {}
    public Rectangle(double width){
        this.width = width;
    }
    public Rectangle(double width, double length){
        this.width = width;
        this.length = length;
    }
    public Rectangle(String color, boolean filled, double width){
        super(color, filled);
        this.width = width;
    }
    public Rectangle(String color, boolean filled, double width, double length) {
        super(color, filled);
        this.width = width;
        this.length = length;
    }

    public void setWidth(double width) {
        if(width < 0) throw new IllegalArgumentException("Width must be positive number.");
        this.width = width;
    }
    public void setLength(double length) {
        if(length < 0) throw new IllegalArgumentException("Height must be positive number.");
        this.length = length;
    }

    public double getLength() {
        return length;
    }
    public double getWidth() {
        return width;
    }

    public double getArea(){
        return length * width;
    }
    public double getPerimeter(){
        return 2 * (width + length);
    }

    @Override
    public String toString() {
        return "==========================" +
                "\n      Rectangle info " +
                "\n color: " + getColor() +
                "\n is Filled: " + isFilled() +
                "\n Width: " + width +
                "\n Height: " + length +
                "\n Area: " + getArea() +
                "\n Perimeter: " + getPerimeter() +
                "\n==========================";
    }
}
