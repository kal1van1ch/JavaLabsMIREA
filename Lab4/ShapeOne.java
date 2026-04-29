package Lab4;

public abstract class ShapeOne {

    protected String color = "red";
    protected boolean filled = true;

    public ShapeOne(){}

    public ShapeOne(String color, boolean filled){
        this.color = color;
        this.filled = filled;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFilled(boolean filled){
        this.filled = filled;
    }

    public String getColor(){
        return color;
    }

    public boolean isFilled() {
        return filled;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract String toString();


}
