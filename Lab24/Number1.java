package Lab24;

public class Number1 {
    public static void main(String[] args) {
        ConcreteFactory fac = new ConcreteFactory();
        Complex number1 = fac.createComplex(2, 5);
        System.out.println(number1);
        number1.add(fac.createComplex(3, 7));
        System.out.println(number1);
        number1.sub(fac.createComplex(1, 4));
        System.out.println(number1);
        number1.mult(fac.createComplex(2, 2));
        System.out.println(number1);
        number1.div(fac.createComplex(3, 3));
        System.out.println(number1);
        number1.mult(fac.createComplex(3, 3));
        System.out.println(number1);
        number1.add(fac.createComplex(13, -14));
        System.out.println(number1);
        number1.getAbs();
    }
}
