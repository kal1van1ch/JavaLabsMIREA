package Lab14;
import java.util.Scanner;
import java.util.StringTokenizer;


public class Number1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Введите строку: ");
        //Answer, pop; literal: hahaha
        String row = sc.nextLine();
        System.out.println("Введите разделитель: ");
        String pat = sc.nextLine();
        sc.close();

        StringTokenizer answer = new StringTokenizer(row, pat);

        while(answer.hasMoreTokens()){
            System.out.println(answer.nextToken().trim());
        }
    }
}
