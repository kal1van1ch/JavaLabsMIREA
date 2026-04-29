package Lab26;
import java.util.Iterator;


public interface MyInterfaceOfIterator<T> {
    public abstract void add(T elem);
    public abstract T get();
    public abstract int size();
    public abstract Iterator<T> iterator();
}
