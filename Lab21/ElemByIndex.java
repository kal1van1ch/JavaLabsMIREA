package Lab21;
import java.util.Arrays;

public class ElemByIndex<T> {

    protected T[] arr;
    protected int size;

    public ElemByIndex(int size){
        this.size = size;
        this.arr = (T[]) new Object[size];

        for(int i = 0; i < size; i++){
            arr[i] = null;
        }
    }

    public void append(T elem, int index){
        outOfRangeIndex(index);
        arr[index] = elem;
    }

    public void getElemByIndex(int index){
        outOfRangeIndex(index);
        System.out.println(arr[index]);
    }

    public void showArr(){
        System.out.println(Arrays.toString(arr));
    }

    private void outOfRangeIndex(int index){
        if(index >= size){
            throw new OutOfRangeIndex("Индекс вне диапазона");
        }
    }
}
