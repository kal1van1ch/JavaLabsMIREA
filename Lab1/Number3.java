package Lab1;
import java.util.Scanner;

public class Number3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double[] arr = new double[5];
        double sum = 0.0;
        double aver = 0.0;
        int arrLength = arr.length;

        System.out.println("Enter 5 numbers (int)");
        for (int i = 0; i < arrLength; i++){
            arr[i] = scan.nextDouble();
        }

        for (int i = 0; i < arrLength; i++){
            sum += arr[i];
        }

        aver = sum / arrLength;

        System.out.printf("Summa: %.2f\nAverage: %.2f\n", sum, aver);
    }
}
