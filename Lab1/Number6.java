package Lab1;

public class Number6 {
    public static void main(String[] args) {
        for(int i = 1; i <= 10; i++){
            double sum = 0.0;
            for(int j = 1; j <= i; j++){
                sum += 1.0 / j;
            }
            System.out.printf("%.3f\n", sum);
        }
    }
}
