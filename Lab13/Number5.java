package Lab13;

public class Number5 {
    public static void main(String[] args) {
        PhoneNumber phone = new PhoneNumber("88005553535");
        System.out.println(phone.getNumber());
        phone.setNumber("+79938451263");
        System.out.println(phone.getNumber());
    }
}
