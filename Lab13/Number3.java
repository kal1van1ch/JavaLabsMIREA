package Lab13;

public class Number3 {
    public static void main(String[] args) {
        Address address = new Address();
        address.delimitByComma("Проспект, Вернандского, дом 78");
        address.delimitByDifferentSymbols("Сторомынка.     дом; 20");
    }
}
