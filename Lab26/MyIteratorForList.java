package Lab26;
import java.util.Iterator;
import java.util.List;

public class MyIteratorForList<T> implements Iterator<T> {

    protected List<T> lst;
    protected int size;

    public MyIteratorForList(List<T> lst){
        this.lst = lst;
        this.size = 0;
    }

    @Override
    public boolean hasNext() {
        return size < lst.size();
    }

    @Override
    public T next() {
        return lst.get(size++);
    }
}
