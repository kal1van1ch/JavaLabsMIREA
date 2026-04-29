package Lab9;

public class Number1 {
    public static void main(String[] args) {
        Student[] idNumber = {
                new Student("Mikhail", 1488),
                new Student("Artyom", 52),
                new Student("Andrew", 2),
                new Student("Matwey", 420)
        };

        Student[] answer = InsertionSortOfArray.inserSort(idNumber);

        for(Student student: answer){
            System.out.println(student.getName() + " " + student.getAge());
        }
    }
}
