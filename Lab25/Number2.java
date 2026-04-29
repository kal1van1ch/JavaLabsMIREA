package Lab25;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class Number2 {
    public static void main(String[] args) {
        String pat = "abcdefghijklmnopqrstuv18340";
        String row1 = "abcdefghijklmnopqrstuv18340";
        String row2 = "abcdefghijklmnoasdfasdpqrstuv18340";
        Pattern p = Pattern.compile(pat);
        Matcher m1 = p.matcher(row1);
        Matcher m2 = p.matcher(row2);

        System.out.println(m1.matches());
        System.out.println(m2.matches());
    }
}
