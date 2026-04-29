package Lab23;
import java.util.Arrays;


public class ArrayQueueModule {
    protected static int head = -1;
    protected static int tail = -1;
    protected final static int size = 5;
    protected static int[] queue = new int[size];

    private ArrayQueueModule(){}

    public static boolean isEmpty(){
        return tail == -1;
    }

    public static boolean isFull(){
        return head == 0 && tail == size - 1;
    }

    public static int element(){
        if(head == -1){
            throw new IndexOutOfBoundsException("ОЧередь пуста");
        }
        else{
            return queue[head];
        }
    }

    public static void enQueue(int elem){
        if(head == -1 || !isFull()){
            head = 0;
            tail += 1;
            queue[tail] = elem;
        }
        else{
            throw new IndexOutOfBoundsException("Очередь переполнена");
        }
    }

    public static int deQueue(){

        if(isEmpty()){
            throw new IndexOutOfBoundsException("Очередь пуста");
        }

        else if(tail < head){
            head = -1;
            tail = -1;
            throw new IndexOutOfBoundsException("Очередь пуста");
        }

        else{
            int elem = queue[head];
            move();
            tail--;
            return elem;
        }
    }

    private static void move(){
        for(int i = tail; i > 0; i--){
            int temp = queue[i - 1];
            queue[i - 1] = queue[tail];
            queue[tail] = temp;
        }
        queue[tail] = 0;
    }

    public static void clear(){
        if(isEmpty()){
            System.out.println("Чисто");
            return;
        }

        for(int i = 0; i <= tail; i++){
            queue[i] = 0;
        }
        head = -1;
        tail = -1;
    }

    public static void show(){
        System.out.println(Arrays.toString(queue));
    }

    public static void size(){
        System.out.println(tail + 1);;
    }
}
