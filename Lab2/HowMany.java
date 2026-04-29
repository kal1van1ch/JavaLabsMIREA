package Lab2;
import java.util.Scanner;

public class HowMany {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String frase = s.nextLine();
        String[] answer = frase.split("\\s+");
        System.out.println(answer.length);
    }
}
