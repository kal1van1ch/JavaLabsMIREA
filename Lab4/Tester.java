package Lab4;


public class Tester {

    public static void main(String[] args) {

        Shape circle = new Circle();
        Shape rectangle = new Rectangle();
        Shape square = new Square();

        System.out.println(circle.getType());
        System.out.println(circle.getArea());
        System.out.println(circle.getPerimeter());
        System.out.println(circle.toString());
        System.out.println("\n\n");

        System.out.println(rectangle.getType());
        System.out.println(rectangle.getArea());
        System.out.println(rectangle.getPerimeter());
        System.out.println(rectangle.toString());
        System.out.println("\n\n");

        System.out.println(square.getType());
        System.out.println(square.getArea());
        System.out.println(square.getPerimeter());
        System.out.println(square.toString());
    }
}