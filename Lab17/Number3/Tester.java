package Lab17.Number3;

public class Tester {
    public static void main(String[] args) {
        Processing test = new Processing();

        test.append(new Student("Mih", 18, "Inj"));
        test.show();
        test.append(new Student("Art", 19, "Avi"));
        test.show();
        test.append(new Student("And", 19, "Gen"));
        test.show();
        test.cycling();
        test.show();
    }
}
