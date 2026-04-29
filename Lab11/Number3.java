package Lab11;

public class Number3 {
    public static void main(String[] args) {
        Student clock = new Student("Mikhail", "Dolgopolov", "kiberfiz", 2, 21, 90, "21-11-2006 16:20");
        System.out.println(clock.toString("SHORT"));
        System.out.println(clock.toString("MEDIUM"));
        System.out.println(clock.toString("LONG"));
    }
}
