package Lab10;
import java.util.ArrayList;
import java.util.Comparator;


public class MergeSort implements Comparator<Student> {

    @Override
    public int compare(Student one, Student two){
        return one.getMeanMark() - two.getMeanMark();
    }

    public static ArrayList<Student> mergeSort(ArrayList<Student> arr, Comparator<Student> comparator){
        if(arr.size() < 2){
            return arr;
        }

        ArrayList<Student> arr1 = new ArrayList<>(arr.subList(0, arr.size() / 2));
        ArrayList<Student> arr2 = new ArrayList<>(arr.subList(arr.size() / 2, arr.size()));

        arr1 = mergeSort(arr1, comparator);
        arr2 = mergeSort(arr2, comparator);

        return mergeSortHelper(arr1, arr2, comparator);
    }

    private static ArrayList<Student> mergeSortHelper(ArrayList<Student> arr1,
                                                      ArrayList<Student> arr2,
                                                      Comparator<Student> comparator){
        ArrayList<Student> arrAnswer = new ArrayList<>();

        int arr1Position = 0;
        int arr2Position = 0;
        int length = arr1.size() + arr2.size();

        for(int i = 0; i < length; i++){

            if(arr1Position == arr1.size()){
                arrAnswer.add(arr2.get(arr2Position));
                arr2Position++;
            }

            else if(arr2Position == arr2.size()){
                arrAnswer.add(arr1.get(arr1Position));
                arr1Position++;
            }

            else if(comparator.compare(arr1.get(arr1Position), arr2.get(arr2Position)) >= 0){
                arrAnswer.add(arr1.get(arr1Position));
                arr1Position++;
            }

            else if(comparator.compare(arr1.get(arr1Position), arr2.get(arr2Position)) < 0){
                arrAnswer.add(arr2.get(arr2Position));
                arr2Position++;
            }
        }

        return arrAnswer;
    }
}
