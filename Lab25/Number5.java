package Lab25;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class Number5 {
    public static void main(String[] args) {

        Pattern p = Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)[0-9a-zA-Z_]{8,}$");
        Matcher m1 = p.matcher("F032_Password");
        Matcher m2 = p.matcher("TrySpy1");
        Matcher m3 = p.matcher("smart_pass");
        Matcher m4 = p.matcher("A007");
        System.out.println(m1.matches());
        System.out.println(m2.matches());
        System.out.println(m3.matches());
        System.out.println(m4.matches());
    }
}
