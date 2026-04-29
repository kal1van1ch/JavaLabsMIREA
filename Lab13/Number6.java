package Lab13;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;


public class Number6 {
    public static void main(String[] args) {
        StringBuilder input = new StringBuilder();

        try{
            Scanner s = new Scanner(new File("C:/Users/user/Documents/Java/MireaLabsJava/Lab13/for_test.txt"));
            while(s.hasNext()){
                input.append(s.nextLine()).append(" ");
            }
            StringBuilder result = PrettyRow.getLine(input);
            System.out.println(result);
        }
        catch (FileNotFoundException e){
            System.out.println("Файл не найден");
        }
    }
}