package Lab23;

public class QueueNode<T> {

    protected T val;
    protected QueueNode<T> next;

    public QueueNode(T val, QueueNode<T> next){
        this.val = val;
        this.next = next;
    }

    public T getVal() {
        return val;
    }

    public QueueNode<T> getNext() {
        return next;
    }

    public void setVal(T val) {
        this.val = val;
    }

    public void setNext(QueueNode<T> next) {
        this.next = next;
    }
}
