package Lab7;

public class Number7 {
    public static void main(String[] args) {
        Printable[] title = new Printable[]{
                new Magazine("Cooking"),
                new Magazine("Building"),
                new Magazine("Digging"),
                new Magazine("Swimming"),
                new Magazine("Programming")
        };
        Magazine.printBooks(title);
    }
}
