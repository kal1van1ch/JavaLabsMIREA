package Lab8;
import java.util.HashSet;
import java.util.Set;


public class Number7 {
    public static Set<Integer> simpleDividers(int number){
        Set<Integer> answer = new HashSet<>();
        if(number == 1){
            return answer;
        }
        fillingSet(number, 2, answer);
        return answer;
    }

    private static void fillingSet(int number, int delimiter, Set<Integer> answer){
        if(number == 1){
            return;
        }
        else if(number % delimiter == 0){
            answer.add(delimiter);
            fillingSet(number / delimiter, delimiter, answer);
        }
        else{
            fillingSet(number, delimiter + 1, answer);
        }
    }
}
