package Lab13;

public class Number1 {
    public static void main(String[] args) {

        PointsNumber1 str = new PointsNumber1();

        str.newStr("I like Java!!!");
        str.printLastElem();
        str.endsWith("!!!");
        str.startsWith("I like");
        str.contains("Java");
        str.findPosition("Java");
        str.replaceSymbols("a", "o");
        str.goToUpperCase();
        str.goToLowerCase();
        str.cutString();
    }
}
