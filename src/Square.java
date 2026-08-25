public class Square extends Rectangle{
    public Square(){}
    public Square(double side){
        super(side, side);
    }
    public Square(String color, boolean filled, double side){
        super(color, filled, side, side);
    }
    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }
    @Override
    public void setWidth(double width) {
        this.setSide(width);
    }

    @Override
    public void setLength(double length) {
        this.setSide(length);
    }

    public double getSide() {
        return super.getWidth();
    }


    @Override
    public String toString() {
        return "==========================" +
                "\n        Square info " +
                "\n color: " + getColor() +
                "\n is Filled: " + isFilled() +
                "\n Side: " + getWidth() +
                "\n Area: " + getArea() +
                "\n Perimeter: " + getPerimeter() +
                "\n==========================";
    }
}
