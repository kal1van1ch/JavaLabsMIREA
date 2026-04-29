package Lab23;
import java.util.Arrays;


public class ArrayQueue<T> {
    protected int head;
    protected int tail;
    protected final int size = 5;
    protected T[] queue;

    public ArrayQueue(){
        this.head = -1;
        this.tail = -1;
        this.queue = (T[]) new Object[size];
    }

    public boolean isEmpty(){
        return tail == -1;
    }

    public boolean isFull(){
        return head == 0 && tail == size - 1;
    }

    public T element(){
        if(head == -1){
            throw new IndexOutOfBoundsException("ОЧередь пуста");
        }
        else{
            return queue[head];
        }
    }

    public void enQueue(T elem){
        if(head == -1 || !isFull()){
            head = 0;
            tail += 1;
            queue[tail] = elem;
        }
        else{
            throw new IndexOutOfBoundsException("Очередь переполнена");
        }
    }

    public T deQueue(){

        if(isEmpty()){
            throw new IndexOutOfBoundsException("Очередь пуста");
        }

        else if(tail < head){
            head = -1;
            tail = -1;
            throw new IndexOutOfBoundsException("Очередь пуста");
        }

        else{
            T elem = queue[head];
            move();
            tail--;
            return elem;
        }
    }

    private void move(){
        for(int i = tail; i > 0; i--){
            T temp = queue[i - 1];
            queue[i - 1] = queue[tail];
            queue[tail] = temp;
        }
        queue[tail] = null;
    }

    public void clear(){
        if(isEmpty()){
            System.out.println("Чисто");
            return;
        }

        for(int i = 0; i <= tail; i++){
            queue[i] = null;
        }
        head = -1;
        tail = -1;
    }

    public void show(){
        System.out.println(Arrays.toString(queue));
    }

    public void size(){
        System.out.println(tail + 1);;
    }
}
