package Lab4;

public class Rectangle extends Shape {

    public double side1 = 10.0;
    public double side2 = 20.0;

    @Override
    public String getType() {
        return "Это прямоугольник";
    }

    @Override
    public String toString() {
        String row = "Это прямоугольник со сторонами " + side1 + " " + side2;
        return row;
    }

    @Override
    public double getArea() {
        return side1 * side2;
    }

    @Override
    public double getPerimeter() {
        return (side1 + side2) * 2;
    }
}
