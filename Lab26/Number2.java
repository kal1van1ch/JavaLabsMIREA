package Lab26;
import java.util.List;


public class Number2 {
    public static void main(String[] args) {
        List<Integer> lst = List.of(1, 2, 3, 4, 5);
        MyIteratorForList<Integer> myiter = new MyIteratorForList<>(lst);
        while(myiter.hasNext()){
            System.out.println(myiter.next());
        }
    }
}
