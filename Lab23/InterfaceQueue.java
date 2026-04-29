package Lab23;

public interface InterfaceQueue<T> {
    public abstract boolean isEmpty();
    public abstract T element();
    public abstract void enQueue(T elem);
    public abstract T deQueue();
    public abstract void clear();
    public abstract int size();
}
