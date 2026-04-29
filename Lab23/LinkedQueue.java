package Lab23;

public class LinkedQueue<T> extends AbstractQueue<T>{

    protected QueueNode<T> head;
    protected QueueNode<T> tail;
    protected int size;

    public LinkedQueue(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public void enQueue(T elem){
        if(elem == null){
            throw new NullPointerException("Не может быть null");
        }

        QueueNode<T> temp = new QueueNode<>(elem, null);

        if(isEmpty()){
            head = temp;
        }

        else{
            tail.setNext(temp);
        }

        tail = temp;
        size++;
    }

    @Override
    public T deQueue() {
        if(isEmpty()){
            throw new NullPointerException("И так пусто");
        }

        T elem = head.getVal();
        head = head.getNext();
        size--;

        if(head == null){
            tail = null;
        }
        return elem;
    }

    @Override
    public T element() {
        if(isEmpty()){
            throw new NullPointerException("Пустая очередь");
        }

        return head.getVal();
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public int size(){
        return size;
    }

    public void show(){
        if(isEmpty()){
            System.out.println("Очередь пуста");
            return;
        }
        QueueNode<T> cur = head;
        while (cur != null){
            System.out.print(cur.getVal());
            System.out.print(" ");
            cur = cur.getNext();
        }
        System.out.println();
    }
}
