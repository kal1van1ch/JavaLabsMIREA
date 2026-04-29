package Lab14;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class Number5 {
    public static void main(String[] args) {

        String row = "25.12.2020      30-04-2003    1/1/1899   21/11/2006  11.07.1900   03.03.9999";

        Pattern pat = Pattern.compile("(0?[1-9]|[12][0-9]|3[01])[.,/](0?[1-9]|10|11|12)[.,/](19[0-9]{2}|[2-9][0-9][0-9][0-9])");
        Matcher mat = pat.matcher(row);

        while(mat.find()){
            System.out.println(mat.group());
        }
    }
}
