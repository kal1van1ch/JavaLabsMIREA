package Lab25;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class Number22 {
    public static void main(String[] args) {
        String row1 = "(1 + 8) - 9 / 4";
        String row2 = "6 / 5 – 2 * 9";
        Pattern p = Pattern.compile("\\d\\s(?!\\+)");
        Matcher m1 = p.matcher(row1);
        Matcher m2 = p.matcher(row2);

        System.out.println(m1.find());
        System.out.println(m2.find());
    }
}
