package Lab11;
import java.util.Date;


public class Number1 {
    public static void main(String[] args) {
        String surname = "Dolgopolov";

        Date date1 = new Date(125, 9, 5, 16, 20, 0);
        Date date2 = new Date(125, 9, 7, 16, 30, 0);

        System.out.printf("%s\nполучил задание %s\nсдал задание %s", surname, date1, date2);
    }
}
