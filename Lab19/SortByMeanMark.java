package Lab19;
import java.util.ArrayList;
import java.util.Comparator;

public class SortByMeanMark implements Comparator<Student> {

    @Override
    public int compare(Student one, Student two){
        return one.getCourse() - two.getCourse();
    }

    public static void quickSort(ArrayList<Student> arr, int low, int high, Comparator<Student> comparator){
        if(arr.size() == 1){
            return;
        }
        if(low < high){
            int ind = patition(arr, low, high, comparator);
            quickSort(arr, low, ind - 1, comparator);
            quickSort(arr, ind + 1, high, comparator);
        }
    }

    private static int patition(ArrayList<Student> arr, int low, int high, Comparator<Student> comparator){

        Student pivot = arr.get(high);
        int i = low - 1;

        for(int j = low; j < high; j++){
            if(comparator.compare(arr.get(j), pivot) > 0){
                i++;
                Student temp = arr.get(i);
                arr.set(i, arr.get(j));
                arr.set(j, temp);
            }
        }

        Student temp = arr.get(i + 1);
        arr.set(i + 1, arr.get(high));
        arr.set(high, temp);

        return i + 1;
    }
}
