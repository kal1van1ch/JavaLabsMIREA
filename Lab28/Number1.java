package Lab28;
import java.util.HashSet;
import java.util.TreeSet;


public class Number1 {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();
        set.add(3);
        set.add(2);
        set.add(2);
        set.add(1);
        set.add(1);

        System.out.println(set);
        System.out.println(set.getClass());

        ConvertHashSetToTreeSet<Integer> ts = new ConvertHashSetToTreeSet<>();
        TreeSet<Integer> nts = ts.convert(set);
        System.out.println(nts);
        System.out.println(nts.getClass());
    }
}
