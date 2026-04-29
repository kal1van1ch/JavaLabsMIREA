package Lab13;

public class Number2 {
    public static void main(String[] args) {
        Person nameOne = new Person();
        Person nameTwo = new Person("Долгополов");
        Person nameThree = new Person("Долгополов", "Михаил");
        Person nameFour = new Person("Долгополов", "Михаил", "Игоревич");
        nameOne.getFullName();
        nameTwo.getFullName();
        nameThree.getFullName();
        nameFour.getFullName();
    }
}
