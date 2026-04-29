package Lab20;

public class National<T, U, V> {

    private T name;
    private U age;
    private V balance;

    public National(T name, U age, V balance){
        this.name = name;
        this.age = age;
        this.balance = balance;
    }

    public void seResult(){
        String answer = String.format("Name: %s\nAge: %d\nBalance: %.2f", name, age, balance);
        System.out.println(answer);
    }
}
