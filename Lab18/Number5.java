package Lab18;
import java.util.Scanner;


public class Number5 {
    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        Scanner s = new Scanner(System.in);

        String val = s.nextLine();
        String exp = null;

        try{
            String answer1 = demo.getInfoAboutKey(val);
            System.out.println(answer1);
        }
        catch (NullPointerException e){
            System.out.println(e.getMessage());
        }

        try{
            String answer2 = demo.getInfoAboutKey(exp);
            System.out.println(answer2);
        }
        catch (NullPointerException e){
            System.out.println(e.getMessage());
        }

    }
}
