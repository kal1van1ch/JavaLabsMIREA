package Lab11;
import java.util.Calendar;
import java.util.Scanner;


public class Number2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Введите дату в формате dd-MM-yyyy");
        String dateFromUser = s.nextLine();

        String[] arrOfDate = dateFromUser.split("-");

        Calendar inputDate = Calendar.getInstance();
        inputDate.set(Integer.parseInt(arrOfDate[2]), Integer.parseInt(arrOfDate[1]) - 1, Integer.parseInt(arrOfDate[0]));

        Calendar now = Calendar.getInstance();

        if(inputDate.after(now)){
            System.out.println("Введённая дата позже");
        }

        else if(inputDate.before(now)){
            System.out.println("Введённая дата раньше");
        }

        else{
            System.out.println("Введёггая дата сегодгя");
        }


    }
}
