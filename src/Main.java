public class Main {
    public static void main(String[] args){
        Shape shape = new Shape("red", true);
        Circle circle = new Circle( shape.getColor(), shape.isFilled(), 12.0);
        Rectangle rectangle = new Rectangle(shape.getColor(), shape.isFilled(), 12.0, 8.0);
        Square square = new Square(shape.getColor(), shape.isFilled(), rectangle.getWidth());
        try {

            shape.setColor("Green");
            shape.setFilled(false);

            circle.setRadius(7.3);

            rectangle.setHeight(8);
            rectangle.setWidth(4);

            square.setWidth(9);

            System.out.println(shape);
            System.out.println(circle);
            System.out.println(rectangle);
            System.out.println(square);

        }catch (IllegalArgumentException e){
            e.printStackTrace();
        }
    }
}
