package Lab26;
import java.util.Iterator;


public class Number3 {
    public static void main(String[] args) {
        MyList<Integer> lst = new MyList<>();
        lst.add(2);
        lst.add(3);
        lst.add(4);
        lst.add(5);
        lst.add(6);
        lst.add(7);
        lst.add(8);
        lst.add(9);
        lst.show();
        lst.add(10);
        lst.show();
        Iterator<Integer> it = lst.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
