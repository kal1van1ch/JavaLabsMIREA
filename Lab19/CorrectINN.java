package Lab19;

public class CorrectINN {

    public void checkINN(String number) throws IllegalINNException{
        if(number == null || number.length() != 12){
            throw new IllegalINNException("Illegal INN");
        }

        System.out.println("Correct INN");
    }
}
