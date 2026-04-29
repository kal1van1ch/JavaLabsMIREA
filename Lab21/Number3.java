package Lab21;

public class Number3 {
    public static void main(String[] args) {
        ElemByIndex<Integer> test = new ElemByIndex<>(10);
        test.showArr();
        test.append(2, 2);
        test.showArr();
        test.getElemByIndex(2);
        test.getElemByIndex(3);
        test.getElemByIndex(11);
    }
}
