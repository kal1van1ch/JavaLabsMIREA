package Lab4;

public class RectangleOne extends ShapeOne{

    public double width = 1.0;
    public double length = 2.0;

    public RectangleOne(double width, double length){
        this.width = width;
        this.length = length;
    }

    public RectangleOne(double width, double length, String color, boolean filled){
        super(color, filled);
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    @Override
    public double getArea() {
        return width * length;
    }

    @Override
    public double getPerimeter() {
        return (width + length) * 2;
    }

    @Override
    public String toString() {
        return "Это прямоугольник со сторонами " + width + " " + length + " и цветом " + color + "\nЗполнен: " + filled;
    }
}
