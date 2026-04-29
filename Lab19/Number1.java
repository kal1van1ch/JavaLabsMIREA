package Lab19;

public class Number1 {
    public static void main(String[] args) {

        CorrectINN check = new CorrectINN();

        String[] inn = new String[]{"12398", null, "123456789052"};
        for(int i = 0; i < inn.length; i++){
            try{
                check.checkINN(inn[i]);
            }
            catch (IllegalINNException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
