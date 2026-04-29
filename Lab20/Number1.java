package Lab20;

public class Number1 {
    public static void main(String[] args) {
        National<String, Integer, Double> info = new National<>("Mikhail", 18, 100_000.52);
        info.seResult();
    }
}
