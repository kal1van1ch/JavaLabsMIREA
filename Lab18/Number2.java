package Lab18;
import java.util.Scanner;


public class Number2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Введите число: ");
        String strNum = s.next();

        try{
            int num = Integer.parseInt(strNum);
            System.out.println(2 / num);
        }
        catch (NumberFormatException e){
            System.out.println("Это не число");
        }
        catch (ArithmeticException e){
            System.out.println("Нельзя делить на 0");
        }
    }
}
