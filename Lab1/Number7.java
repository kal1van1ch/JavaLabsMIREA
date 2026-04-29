package Lab1;

import java.util.Scanner;

public class Number7 {

    public static long factorial(int number){
        if(number < 0){
            System.out.println("Число должно быть целым и положительным");
            return 0;
        }

        if(number == 0){
            return 1;
        }

        else{
            long answer = 1;
            for (int i = 1; i <= number; i++) {
                answer *= i;
            }
            return answer;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter int number more than -1:");
        int number = scan.nextInt();
        long answer = factorial(number);
        if(answer > 0){
            System.out.printf("Factorial of number %d is %d", number, answer);
        }
    }
}
