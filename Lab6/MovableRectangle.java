package Lab6;
import java.text.MessageFormat;


public class MovableRectangle implements Movable{

    MovablePoint topLeft;
    MovablePoint bottomRight;

    public MovableRectangle(int x1, int y1, int x2, int y2, int xSpeed, int ySpeed){
        this.topLeft = new MovablePoint(x1, y1, xSpeed, ySpeed);
        this.bottomRight = new MovablePoint(x2, y2, xSpeed, ySpeed);
    }

    private boolean checkEqualityOfSpeeds(){
        return (topLeft.xSpeed == bottomRight.xSpeed && topLeft.ySpeed == bottomRight.ySpeed) ? true:false;
    }

    @Override
    public void moveUp() {
        if(checkEqualityOfSpeeds()){
            topLeft.y += topLeft.ySpeed;
            bottomRight.y += bottomRight.ySpeed;
        }
        else{
            System.out.println("Ponts' speeds are different");
        }
    }

    @Override
    public void moveDown() {
        if(checkEqualityOfSpeeds()){
            topLeft.y -= topLeft.ySpeed;
            bottomRight.y -= bottomRight.ySpeed;
        }
        else{
            System.out.println("Ponts' speeds are different");
        }
    }

    @Override
    public void moveLeft() {
        if(checkEqualityOfSpeeds()){
            topLeft.x -= topLeft.xSpeed;
            bottomRight.x -= bottomRight.xSpeed;
        }
        else{
            System.out.println("Ponts' speeds are different");
        }
    }

    @Override
    public void moveRight() {
        if(checkEqualityOfSpeeds()){
            topLeft.x += topLeft.xSpeed;
            bottomRight.x += bottomRight.xSpeed;
        }
        else{
            System.out.println("Ponts' speeds are different");
        }
    }

    public String toString(){
        String paramTopLeft =  MessageFormat.format(
                "Params:\n\nx1: {0}\ny1: {1}\nxSpeed: {2}\nySpeed: {3}\n",
                topLeft.x, topLeft.y, topLeft.xSpeed, topLeft.ySpeed
        );
        String paramBottomRight = MessageFormat.format(
                "\nx2: {0}\ny2: {1}\nxSpeed: {2}\nySpeed: {3}\n",
                bottomRight.x, bottomRight.y, bottomRight.xSpeed, bottomRight.ySpeed
        );
        return paramTopLeft + paramBottomRight;
    }
}
