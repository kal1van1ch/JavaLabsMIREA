package Lab6;

public class Flower implements Nameable{

    private String name;

    public Flower(String name){
        this.name = name;
    }

    @Override
    public String getName(){
        return name;
    }
}