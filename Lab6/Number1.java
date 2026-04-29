package Lab6;

public class Number1 {
    public static void main(String[] args) {
        Movable point = new MovablePoint(1, 1, 1, 1);
        Movable circle = new MovableCircle(4, 9, 7, 5, 3);
        System.out.println(point.toString());
        System.out.println(circle.toString());
        point.moveUp();
        circle.moveDown();
        System.out.println(point.toString());
        System.out.println(circle.toString());
    }
}
