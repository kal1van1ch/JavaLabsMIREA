package Lab23;

public abstract class AbstractQueue<T> implements InterfaceQueue<T>{
    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public T element() {
        return null;
    }

    @Override
    public void enQueue(T elem) {

    }

    @Override
    public T deQueue() {
        return null;
    }

    @Override
    public void clear() {

    }

    @Override
    public int size(){
        return 0;
    }
}
