package Lab4;

public class SquareOne extends RectangleOne {

    public SquareOne(){
        super(1.0, 1.0);
    }

    public SquareOne(double side){
        super(side, side);
    }

    public SquareOne(double side, String color, boolean filled){
        super(side, side, color, filled);
    }

    public double getSide(){
        return width;
    }

    public void setSide(double side){
        this.width = side;
        this.length = side;
    }

    @Override
    public void setWidth(double side) {
        super.setWidth(side);
    }

    @Override
    public void setLength(double side){
        super.setLength(side);
    }

    @Override
    public String toString(){
        return "Это квадрат со стороной " + width + " и цветом " + color + "\nЗполнен: " + filled;
    }
}
