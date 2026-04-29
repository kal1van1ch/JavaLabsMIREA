package Lab7;

public class Number5 {
    public static void main(String[] args) {
        StrInterface strWork = new ProcessStrings();
        System.out.printf("Обратная строка: %s\n", strWork.reverse("abcx"));
        System.out.printf("Модернизированная строка (нечётные элементы) : %s\n", strWork.newRow("AbCdEfG"));
        System.out.printf("Число символов в строке: %s\n", strWork.amountOfSymbols("abcde"));
    }
}
