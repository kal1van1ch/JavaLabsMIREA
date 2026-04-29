package Lab6;
import java.text.MessageFormat;


public class MovableCircle implements Movable {

    public int radius;
    public MovablePoint center;

    public MovableCircle(int x, int y, int xSpeed, int ySpeed, int radius){
        this.radius = radius;
        this.center = new MovablePoint(x, y, xSpeed, ySpeed);
    }

    @Override
    public void moveUp() {
        center.moveUp();
    }

    @Override
    public void moveDown() {
        center.moveDown();
    }

    @Override
    public void moveLeft() {
        center.moveLeft();
    }

    @Override
    public void moveRight() {
        center.moveRight();
    }

    public String toString(){
        return MessageFormat.format("Params:\nx: {0}\ny: {1}\nxSpeed: {2}\nySpeed: {3}\nradius: {4}\n", center.x, center.y, center.xSpeed, center.ySpeed, radius);
    }
}
