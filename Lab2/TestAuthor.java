package Lab2;
import java.util.Scanner;

public class TestAuthor {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        //number1
        Author author = new Author("Mikhail", "pupailupa@gmail.com", 'M');
        System.out.println("Name: " + author.getName());
        System.out.println("Email: " + author.getEmail());
        System.out.println("Gender: " + author.getGender() + "\n\n");
        System.out.println(author.toString());

        System.out.println("\n\nEnter new eamil:");
        String newEmail = s.nextLine();

        author.setEmail(newEmail);

        System.out.println("\n\n" + author.toString());
    }
}
