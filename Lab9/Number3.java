package Lab9;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;


public class Number3 {
    public static void main(String[] args) {
        List<Integer> marksOfMFTI = new ArrayList<>(Arrays.asList(299, 280, 187, 281, 195, 52));
        List<Integer> marksOfMIREA = new ArrayList<>(Arrays.asList(281, 256, 261, 189));
        List<Integer> allMarks = new ArrayList<>();
        allMarks.addAll(marksOfMIREA);
        allMarks.addAll(marksOfMFTI);

        for(int i = 1; i < allMarks.size(); i++){
            int j = i - 1;
            int num = allMarks.get(i);
            while(j >= 0 && allMarks.get(j) > num){
                allMarks.set(j + 1, allMarks.get(j));
                j -= 1;
            }
            allMarks.set(j + 1, num);
        }
        System.out.println(allMarks);
    }
}
