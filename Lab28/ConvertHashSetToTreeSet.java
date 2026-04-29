package Lab28;
import java.util.TreeSet;
import java.util.HashSet;

public class ConvertHashSetToTreeSet<T> {

    public TreeSet<T> convert(HashSet<T> set){
        return new TreeSet<T>(set);
    }
}
