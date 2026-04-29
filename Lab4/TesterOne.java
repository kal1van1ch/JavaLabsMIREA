package Lab4;

public class TesterOne {
    public static void main(String[] args) {

        RectangleOne rec = new RectangleOne(15, 20);
        System.out.println(rec.getArea());
        System.out.println(rec.getPerimeter());
        System.out.println(rec.toString());
        System.out.println("\n\n");

        SquareOne sq = new SquareOne(10);
        System.out.println(sq.getArea());
        System.out.println(sq.getPerimeter());
        System.out.println(sq.toString());
        System.out.println(sq.getSide());
        sq.setColor("blue");
        System.out.println(sq.toString());
        System.out.println("\n\n");

        ShapeOne sho = new CircleOne(15);
        System.out.println(sho.getArea());
        System.out.println(sho.toString());
        System.out.println("\n\n");

    }
}
