package Lab7;

public class Magazine implements Printable {

    public String title;

    public Magazine(String title){
        this.title = title;
    }

    @Override
    public String printTitle(){
        return title;
    }

    public static void printBooks(Printable[] printable){
        System.out.println("List of journals:");
        for(Printable item: printable){
            System.out.println(item.printTitle());
        }
    }
}
