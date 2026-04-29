package Lab7;

public class MathFunc implements MathCalculable{

    public double lenOfCircle(double radius){
        return 2 * PI * radius;
    }

    @Override
    public double pow(double num, int power) {
        return Math.pow(num, power);
    }

    @Override
    public double abs(double num, double imag) {
        return Math.sqrt(num * num + imag * imag);
    }
}
