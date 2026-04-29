package Lab26;
import java.util.Iterator;
import java.util.Arrays;


public class MyList<T> implements MyInterfaceOfIterator<T>{

    protected int size;
    protected T[] arr;

    public MyList(){
        this.size = 0;
        this.arr = (T[]) new Object[8];
    }

    @Override
    public void add(T elem) {
        if(size >= arr.length){
            expand();
        }
        arr[size++] = elem;
    }

    @Override
    public T get() {
        if(size == 0){
            throw new NullPointerException("Лист пуст");
        }
        return arr[size];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new MyIteratorForMyList<T>(arr, size);
    }

    private void expand(){
        T[] newArr = (T[]) new Object[arr.length * 2];
        System.arraycopy(arr, 0, newArr, 0, arr.length);
        arr = newArr;
    }

    public void show(){
        if(size > 0){
            System.out.println(Arrays.toString(arr));
        }
        else{
            System.out.println("Пусто");
        }
    }
}
