package Lab6;

import Lab4.Rectangle;

public class Number2 {
    public static void main(String[] args) {
        Movable rectangle = new MovableRectangle(1, 1, 3, 3,1, 2);
        System.out.println(rectangle.toString());
        rectangle.moveDown();
        System.out.println(rectangle.toString());
    }
}
