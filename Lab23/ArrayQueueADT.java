package Lab23;
import java.util.Arrays;


public class ArrayQueueADT<T> {
    protected int head;
    protected int tail;
    protected final int size = 5;
    protected T[] queue;

    public ArrayQueueADT(){
        head = -1;
        tail = -1;
        queue = (T[]) new Object[size];
    }

    public static <T> boolean isEmpty(ArrayQueueADT<T> q){
        return q.tail == -1;
    }

    public static <T> boolean isFull(ArrayQueueADT<T> q){
        return q.head == 0 && q.tail == q.size - 1;
    }

    public static <T> T element(ArrayQueueADT<T> q){
        if(q.head == -1){
            throw new IndexOutOfBoundsException("ОЧередь пуста");
        }
        else{
            return q.queue[q.head];
        }
    }

    public static <T> void enQueue(ArrayQueueADT<T> q, T elem){
        if(q.head == -1 || !isFull(q)){
            q.head = 0;
            q.tail += 1;
            q.queue[q.tail] = elem;
        }
        else{
            throw new IndexOutOfBoundsException("Очередь переполнена");
        }
    }

    public static <T> T deQueue(ArrayQueueADT<T> q){

        if(isEmpty(q)){
            throw new IndexOutOfBoundsException("Очередь пуста");
        }

        else if(q.tail < q.head){
            q.head = -1;
            q.tail = -1;
            throw new IndexOutOfBoundsException("Очередь пуста");
        }

        else{
            T elem = q.queue[q.head];
            move(q);
            q.tail--;
            return elem;
        }
    }

    private static <T> void move(ArrayQueueADT<T> q){
        for(int i = q.tail; i > 0; i--){
            T temp = q.queue[i - 1];
            q.queue[i - 1] = q.queue[q.tail];
            q.queue[q.tail] = temp;
        }
        q.queue[q.tail] = null;
    }

    public static <T> void clear(ArrayQueueADT<T> q){
        if(isEmpty(q)){
            System.out.println("Чисто");
            return;
        }

        for(int i = 0; i <= q.tail; i++){
            q.queue[i] = null;
        }
        q.head = -1;
        q.tail = -1;
    }

    public static <T> void show(ArrayQueueADT<T> q){
        System.out.println(Arrays.toString(q.queue));
    }

    public static <T> void size(ArrayQueueADT<T> q){
        System.out.println(q.tail + 1);;
    }
}
