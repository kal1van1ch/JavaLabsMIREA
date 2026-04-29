package Lab9;

public class Number4 {
    public static void main(String[] args) {

        Budget[] budget = {
                new Budget("My", 10_000),
                new Budget("papa", 250_000),
                new Budget("mama", 100_000)
        };

        Goods[] goods = {
                new Goods("TV", 50_000),
                new Goods("Phone", 40_000),
                new Goods("Fridge", 75_000),
                new Goods("Motorbike", 200_000)
        };

        final int GOODSLENGTH = goods.length;
        final int BUDGETLENGTH = budget.length;

        for(int i = 0; i < BUDGETLENGTH; i++){
            for(int j = 0; j < GOODSLENGTH; j++){
                if(budget[i].compareTo(goods[j]) >= 0){
                    System.out.println("Can bye " + goods[j].name + " with " + budget[i].name + " budget");
                }
                else{
                    System.out.println("Can\'t bye " + goods[j].name + " with " + budget[i].name + " budget");
                }
            }
            System.out.println('\n');
        }
    }
}
