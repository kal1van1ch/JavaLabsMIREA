package Lab8;

public class Number10 {
    public static int reversedNumber(int number){
        String num = Integer.toString(number);
        final int LENGTH = num.length() - 1;
        String answer = "";
        answer = funcOfReversingNumber(num, LENGTH, answer);
        return Integer.parseInt(answer);
    }

    private static String funcOfReversingNumber(String number, int len, String answer){
        if(len < 0){
            return answer;
        }
        answer += number.charAt(len);
        len -= 1;
        return funcOfReversingNumber(number, len, answer);
    }
}
