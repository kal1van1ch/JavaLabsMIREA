package Lab9;

public class Budget implements Comparable<Goods>{
    protected int budget;
    protected String name;

    public Budget(String name, int budget){
        this.name = name;
        this.budget = budget;
    }

    public int getBudget() {
        return budget;
    }

    @Override
    public int compareTo(Goods other){
        return this.budget - other.price;
    }
}
