package Lab14;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class Number3 {
    public static void main(String[] args) {

        String row = "25.00 USD EUR, sjkdhfkj sjfdjk  cjnjse djkenf 44EUR, 0.0077 RUB 5555 RUB jshfshf 300    USD sfdsfhskj 300 $";

        Pattern pat = Pattern.compile("\\d+([.,]{1}\\d+)?\\s{0,1}([$€₽]|USD|EUR|RUB){1}");
        Matcher mat = pat.matcher(row);

        while(mat.find()){
            System.out.println(mat.group());
        }

    }
}
