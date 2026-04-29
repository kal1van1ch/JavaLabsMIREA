package Lab9;

public class InsertionSortOfArray {
    public static Student[] inserSort(Student[] idNumber){
        for(int i = 1; i < idNumber.length; i++){
            int j = i - 1;
            Student key = idNumber[i];
            while (j >= 0 && idNumber[j].compareTo(key) > 0){
                idNumber[j + 1] = idNumber[j];
                j -= 1;
            }
            idNumber[j + 1] = key;
        }
        return idNumber;
    }
}
