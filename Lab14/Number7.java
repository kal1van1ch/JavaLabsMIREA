package Lab14;
import java.awt.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.regex.PatternSyntaxException;


public class Number7 {
    public static void main(String[] args) {

        String[] emails = new String[]{
                "example@org.ru",
                "myemail@gmail.com",
                "incorrectemail@@haha.com",
                "onemoreincorrect@@.com",
                "hahadunneumeetpochtusostavit@",
                "nunakonectoverno@hahamolodec.balli"
        };

        Pattern pat = Pattern.compile("\\w+@\\w+\\.\\w+(\\.\\w+)?");
        Matcher mat;

        for(int i = 0; i < emails.length; i++){
            mat = pat.matcher(emails[i]);
            if(mat.matches()){
                System.out.println(emails[i]);
            }
        }
    }
}
