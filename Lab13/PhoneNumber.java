package Lab13;

public class PhoneNumber {

    protected String number;

    public PhoneNumber(String number){
        this.number = number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getNumber(){
        StringBuilder trueNumber = new StringBuilder(number);
        StringBuilder answer = new StringBuilder();

        if(trueNumber.charAt(0) == '8'){
            trueNumber.replace(0, 1, "+7");

            answer.append(trueNumber.substring(0, 2));
            answer.append(" ");
            answer.append(trueNumber.substring(2, 5));
            answer.append("-");
            answer.append(trueNumber.substring(5, 8));
            answer.append("-");
            answer.append(trueNumber.substring(8));

            return answer.toString();
        }

        answer.append(trueNumber.substring(0, 2));
        answer.append(" ");
        answer.append(trueNumber.substring(2, 5));
        answer.append("-");
        answer.append(trueNumber.substring(5, 8));
        answer.append("-");
        answer.append(trueNumber.substring(8));

        return answer.toString();
    }
}
