package Lab10;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;


public class TestSorts {

    public static void setArrayy(ArrayList<Student> idNumber, Student info){
        idNumber.add(info);
    }

    public static void outArray(ArrayList<Student> idNumber){
        for(Student i: idNumber){
            System.out.println(String.format(
                    "Name: %s\nSurname: %s\nSpeciality: %s\nCourse: %d\nGroup: %d\nMean mark: %d\n",
                    i.getName(),
                    i.getLastName(),
                    i.getSpeciality(),
                    i.getCourse(),
                    i.getGroup(),
                    i.getMeanMark()
                    )
            );
        }
    }

    public static void outMarksQuick(ArrayList<Student> idNumber){
        for(Student i: idNumber){
            System.out.println(i.getMeanMark());
        }
        System.out.println('\n');
    }

    public static void outMarksQuickByCourse(ArrayList<Student> idNumber){
        for(Student i: idNumber){
            System.out.println(i.getCourse());
        }
        System.out.println('\n');
    }

    public static void outMarksMerge(ArrayList<Student> idNumber){
        for(Student i: idNumber){
            System.out.println(i.getMeanMark());
        }
        System.out.println('\n');
    }

    public static void main(String[] args) {

        ArrayList<Student> idNumber = new ArrayList<>(
                List.of(
                        new Student("Artyom", "Morozov", "aviator", 4, 31, 75),
                        new Student("Mikhail", "Dolgopolov", "kiberfiz", 2, 21, 90),
                        new Student("Andrew", "Berezin", "dvigatelestroenie", 2, 41, 93),
                        new Student("Matwey", "Hudyakov", "geodeziya", 3, 13, 70)
                )
        );

        ArrayList<Student> idNumber1 = new ArrayList<>(
                List.of(
                        new Student("Artyom", "Morozov", "aviator", 4, 31, 76),
                        new Student("Mikhail", "Dolgopolov", "kiberfiz", 2, 21, 91),
                        new Student("Andrew", "Berezin", "dvigatelestroenie", 2, 41, 94),
                        new Student("Matwey", "Hudyakov", "geodeziya", 3, 13, 71)
                )
        );


        int low = 0;
        int high = idNumber.size() - 1;

        Comparator comp = new QuickSort();
        QuickSort.quickSort(idNumber, low, high, comp);
        outMarksQuick(idNumber);

        Comparator comp1 = new SortByCourse();
        SortByCourse.quickSort(idNumber, low, high, comp1);
        outMarksQuickByCourse(idNumber);

        Comparator comp2= new MergeSort();
        ArrayList<Student> answerForMerge = MergeSort.mergeSort(idNumber1, comp2);
        outMarksMerge(answerForMerge);

        outArray(idNumber);

        ArrayList<Student> merged = MergeTwoLists.mergeTwoLists(idNumber, idNumber1);
        high = merged.size() - 1;

        Comparator comp3 = new QuickSort();
        QuickSort.quickSort(merged, low, high, comp3);
        outMarksQuick(merged);
    }
}
