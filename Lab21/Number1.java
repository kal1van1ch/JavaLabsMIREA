package Lab21;
import java.util.List;

public class Number1 {
    public static void main(String[] args) {
        Converter<Integer> con = new Converter<Integer>();
        List<Integer> answ = con.converter(new Integer[]{1, 2, 3});
        System.out.println(answ);
    }
}
