package Lab17.Number2;

public class Tester {
    public static void main(String[] args) {
        Processing test = new Processing();

        test.append(new Student("M", 18, "I"));
        test.show();
        test.append(new Student("Ar", 19, "A"));
        test.show();
        test.append(new Student("An", 19, "G"));
        test.show();
        test.appendAtStart(new Student("Mat", 19, "U"));
        test.show();
        test.remove();
        test.remove();
        test.removeFromStart();
        test.show();
    }
}
