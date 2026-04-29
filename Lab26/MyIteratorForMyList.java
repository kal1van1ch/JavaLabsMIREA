package Lab26;
import java.util.Iterator;


public class MyIteratorForMyList<T> implements Iterator<T> {

    protected int size;
    protected T[] arr;
    protected int index = 0;

    public MyIteratorForMyList(T[] arr, int size){
        this.arr = arr;
        this.size = size;
    }

    @Override
    public boolean hasNext() {
        return index < size;
    }

    @Override
    public T next() {
        return arr[index++];
    }
}
