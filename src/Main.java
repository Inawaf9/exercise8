public class Main {
    public static void main(String[] args){
        Shape shape1 = new Shape("red", true);
        Shape shape2 = new Shape("blue", false);
        Shape shape3 = new Shape("green", true);
        Shape shape4 = new Shape("black", false);
        Shape shape5 = new Shape("white", true);

        Circle circle1 = new Circle(shape1.getColor(), shape1.isFilled(), 12.0);
        Circle circle2 = new Circle(shape2.getColor(), shape2.isFilled(), 8.0);
        Circle circle3 = new Circle(shape3.getColor(), shape3.isFilled(), 5.0);
        Circle circle4 = new Circle(shape4.getColor(), shape4.isFilled(), 10.0);
        Circle circle5 = new Circle(shape5.getColor(), shape5.isFilled(), 15.0);

        Rectangle rectangle1 = new Rectangle(circle1.getColor(), circle1.isFilled(), 12.0, 8.0);
        Rectangle rectangle2 = new Rectangle(circle2.getColor(), circle2.isFilled(), 10.0, 6.0);
        Rectangle rectangle3 = new Rectangle(circle3.getColor(), circle3.isFilled(), 7.0, 4.0);
        Rectangle rectangle4 = new Rectangle(circle4.getColor(), circle4.isFilled(), 15.0, 9.0);
        Rectangle rectangle5 = new Rectangle(circle5.getColor(), circle5.isFilled(), 20.0, 5.0);

        Square square1 = new Square(rectangle1.getColor(), rectangle1.isFilled(), rectangle1.getWidth());
        Square square2 = new Square(rectangle2.getColor(), rectangle2.isFilled(), rectangle2.getWidth());
        Square square3 = new Square(rectangle3.getColor(), rectangle3.isFilled(), rectangle3.getWidth());
        Square square4 = new Square(rectangle4.getColor(), rectangle4.isFilled(), rectangle4.getWidth());
        Square square5 = new Square(rectangle5.getColor(), rectangle5.isFilled(), rectangle5.getWidth());

        try {

            shape1.setColor("yellow");
            shape2.setFilled(true);
            shape3.setColor("purple");
            shape4.setFilled(true);
            shape5.setColor("orange");

            circle1.setRadius(7.3);
            circle2.setRadius(9.5);
            circle3.setRadius(4.2);
            circle4.setRadius(11.0);
            circle5.setRadius(6.8);

            rectangle1.setHeight(5);
            rectangle2.setWidth(4);
            rectangle3.setHeight(9);
            rectangle4.setWidth(7);
            rectangle5.setHeight(12);

            square1.setWidth(9);
            square2.setWidth(6);
            square3.setWidth(11);
            square4.setWidth(8);
            square5.setWidth(13);

            System.out.println(shape1);
            System.out.println(shape2);
            System.out.println(shape3);
            System.out.println(shape4);
            System.out.println(shape5);

            System.out.println(circle1);
            System.out.println(circle2);
            System.out.println(circle3);
            System.out.println(circle4);
            System.out.println(circle5);

            System.out.println(rectangle1);
            System.out.println(rectangle2);
            System.out.println(rectangle3);
            System.out.println(rectangle4);
            System.out.println(rectangle5);

            System.out.println(square1);
            System.out.println(square2);
            System.out.println(square3);
            System.out.println(square4);
            System.out.println(square5);

        }catch (IllegalArgumentException e){
            e.printStackTrace();
        }
    }
}