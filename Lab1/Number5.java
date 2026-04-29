package Lab1;

public class Number5 {
    public static void main(String[] args) {
//        //ПКМ.More Run/Debug.Modify Run Configuration.Program arguments(Ввести там аргументы)
        if(args.length == 0){System.out.println("Аргументов нет");}
        else{
            for(int i = 0; i < args.length; i++){
                System.out.println(args[i]);
            }
        }
    }
}
