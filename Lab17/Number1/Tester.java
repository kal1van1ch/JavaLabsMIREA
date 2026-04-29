package Lab17.Number1;

public class Tester {
    public static void main(String[] args) {

        Processing test = new Processing();

        test.append(new Student("Mikhail", 18, "Hahainjener"));
        test.showNode();
        test.append(new Student("Artyom", 19, "Hahaaviator"));
        test.showNode();
        test.append(new Student("Andrey", 19, "Hahageniy"));
        test.showNode();
        test.remove();
        test.showNode();
        System.out.println(test.isEmpty());
        test.clear();
        System.out.println(test.isEmpty());
    }
}
