package Lab19;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.Scanner;

public class Number2{

    public static void outMarksQuick(ArrayList<Student > idNumber){
        for(Student i: idNumber){
            System.out.println(i.getMeanMark());
        }
        System.out.println('\n');
    }

    public static void findByFullName(ArrayList<Student> arr, String substr) throws NoNameException{
        ArrayList<Student> answer = new ArrayList<>();

        for(Student st: arr){
            if((st.getName() + " " + st.getLastName()).toLowerCase().contains(substr.toLowerCase())){
                answer.add(st);
            }
        }

        if(answer.isEmpty()){
            throw new NoNameException("No such full name");
        }

        for(Student ans: answer){
            System.out.printf("%s %s\n", ans.getName(), ans.getLastName());
        }
    }

    public static void main(String[] args) {

        ArrayList<Student> idNumber = new ArrayList<>(
                List.of(
                        new Student("Artyom", "Morozov", 4, 81),
                        new Student("Mikhail", "Dolgopolov", 2, 90),
                        new Student("Andrew", "Berezin", 2, 93),
                        new Student("Matwey", "Hudyakov", 4, 80)
                )
        );

        int low = 0;
        int high = idNumber.size() - 1;

        Comparator<Student> comp = new SortByMeanMark();
        SortByMeanMark.quickSort(idNumber, low, high, comp);
        outMarksQuick(idNumber);

        int trying = 0;
        Scanner s = new Scanner(System.in);

        while(trying < 5){
            String sub = s.nextLine();
            try{
                findByFullName(idNumber, sub);
            }
            catch(NoNameException error){
                System.out.println(error.getMessage());
            }

            trying++;
        }
        s.close();
    }
}
