package Lab2;

public class TestBall {
    public static void main(String[] args) {
        //number2
        Ball ball = new Ball();
        System.out.println(ball.toString());
        ball.setX(5.2);
        ball.setY(3.6);
        System.out.println(ball.toString());
        ball.move(0.8, 0.4);
        System.out.println(ball.toString());
        System.out.println("x: " + ball.getX() + "\n\n");
    }
}
