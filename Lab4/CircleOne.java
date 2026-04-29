package Lab4;

public class CircleOne extends ShapeOne{

    public double radius = 1.0;

    public CircleOne(double radius){
        this.radius = radius;
    }

    public CircleOne(double radius, String color, boolean filled){
        super(color, filled);
        this.radius = radius;
    }

    public double detRadius(){
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public double getPerimeter() {
        return 2 * radius * Math.PI;
    }

    @Override
    public String toString() {
        return "Это круг с радиусом " + radius + " и цветом " + color + "\nЗполнен: " + filled;
    }
}
