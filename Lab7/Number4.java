package Lab7;

public class Number4 {
    public static void main(String[] args) {
        MathCalculable math = new MathFunc();
        System.out.println("Возведение в степень: " + math.pow(5, 3));
        System.out.printf("Модуль: %.2f\n", math.abs(25, 5));

        MathFunc mathematic = new MathFunc();
        System.out.printf("Длина окружности: %.2f\n", mathematic.lenOfCircle(5));
    }
}
