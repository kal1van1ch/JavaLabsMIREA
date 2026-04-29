package Lab9;

public class Goods{
    protected String name;
    protected int price;

    public Goods(String name, int price){
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
