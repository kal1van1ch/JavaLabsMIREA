package Lab18;

public class Number1 {
    public static void main(String[] args) {
        try{
            int a = 2 / 0;
            System.out.println(a);
        }
        catch (ArithmeticException e){
            System.out.println("Нельзя делить на 0");
        }
    }
}
