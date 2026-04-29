package Lab10;
import java.util.ArrayList;


public class MergeTwoLists {

    public static ArrayList<Student> mergeTwoLists(ArrayList<Student> arr1, ArrayList<Student> arr2){
        ArrayList<Student> merged = new ArrayList<>();
        merged.addAll(arr1);
        merged.addAll(arr2);
        return merged;
    }
}
