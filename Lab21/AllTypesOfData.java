package Lab21;

public class AllTypesOfData<T>{

    protected T[] arr;

    public AllTypesOfData(T[] arr){
        this.arr = arr;
    }

    public void showArr(){
        for(T i: arr){
            System.out.println(i);
        }
    }
}
