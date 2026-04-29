package Lab4;

public class Square extends Shape{

    public double side = 5.0;

    @Override
    public String getType() {
        return "Это квадрат";
    }

    @Override
    public String toString() {
        String row = "Это квадрвт со стороной " + side;
        return row;
    }

    @Override
    public double getArea() {
        return Math.pow(side, 2);
    }

    @Override
    public double getPerimeter() {
        return side * 4;
    }
}
