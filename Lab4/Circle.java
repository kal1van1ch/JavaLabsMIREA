package Lab4;

public class Circle extends Shape{

    public double radius = 10.0;

    @Override
    public String getType() {
        return "Это круг";
    }

    @Override
    public String toString() {
        String row = "Это круг с радиусом " + radius;
        return row;
    }

    @Override
    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public double getPerimeter() {
        return Math.PI * 2 * radius;
    }
}
