package Lab20;

public class ShowClass<T, V, K> {

    protected T first;
    protected V second;
    protected K third;

    public ShowClass(T first, V second, K third){
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public void show(){
        System.out.println(first.getClass().getName());
        System.out.println(second.getClass().getName());
        System.out.println(third.getClass().getName());
    }
}
