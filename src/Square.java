public class Square extends Rectangle{

    public Square(){}
    public Square(double width){
        super(width);
    }
    public Square(String color, boolean filled, double width){
        super(color, filled, width);
    }

    @Override
    public void setWidth(double width) {
        if(width < 0) throw new IllegalArgumentException("Width must be positive number.");
        super.setWidth(width);
    }

    @Override
    public double getWidth() {
        return super.getWidth();
    }

    @Override
    public double getArea() {
        return getWidth() * getWidth();
    }
    @Override
    public double getPerimeter() {
        return getWidth() * 4;
    }

    @Override
    public String toString() {
        return "==========================" +
                "\n        Square info " +
                "\n color: " + getColor() +
                "\n is Filled: " + isFilled() +
                "\n Width: " + getWidth() +
                "\n Area: " + getArea() +
                "\n Perimeter: " + getPerimeter() +
                "\n==========================";
    }
}
