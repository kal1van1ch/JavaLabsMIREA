package Lab8;

public class Number8 {
    public static String palindrome(String frase){

        final int LENGTH = frase.length();
        boolean flag = true;

        if(frase.length() == 1){
            return "YES";
        }

        flag = checkPalindrome(frase, frase.length(), 0, flag, LENGTH);
        if(flag){
            return "YES";
        }
        return "NO";
    }

    private static boolean checkPalindrome(String frase, int num, int ind, boolean flag, int LENGTH){
        if(ind == LENGTH / 2 || !flag){
            return flag;
        }
        if(!(frase.charAt(ind) == frase.charAt(num - 1))){
            return false;
        }
        num -= 1;
        ind += 1;
        return checkPalindrome(frase, num, ind, flag, LENGTH);
    }
}
