public class Rectangle extends Shape{
    private double width = 1.0;
    private double height = 1.0;

    public Rectangle() {}
    public Rectangle(double width){
        this.width = width;
    }
    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }
    public Rectangle(String color, boolean filled, double width){
        super(color, filled);
        this.width = width;
    }
    public Rectangle(String color, boolean filled, double width, double height) {
        super(color, filled);
        this.width = width;
        this.height = height;
    }

    public void setWidth(double width) {
        if(width < 0) throw new IllegalArgumentException("Width must be positive number.");
        this.width = width;
    }
    public void setHeight(double height) {
        if(height < 0) throw new IllegalArgumentException("Height must be positive number.");
        this.height = height;
    }

    public double getHeight() {
        return height;
    }
    public double getWidth() {
        return width;
    }

    public double getArea(){
        return height * width;
    }
    public double getPerimeter(){
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "==========================" +
                "\n      Rectangle info " +
                "\n color: " + getColor() +
                "\n is Filled: " + isFilled() +
                "\n Width: " + width +
                "\n Height: " + height +
                "\n Area: " + getArea() +
                "\n Perimeter: " + getPerimeter() +
                "\n==========================";
    }
}
