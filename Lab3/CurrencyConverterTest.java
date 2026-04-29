package Lab3;
import java.util.Scanner;
import java.util.Arrays;


public class CurrencyConverterTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double value = 0.0;
        String currencyWeHave;
        String currencyWeWant;
        String comand = "";
        boolean continuation = true;
        String[] lstOfCurrency = new String[]{"RUB", "USD", "EUR", "JPY", "CNY"};
        CurrencyConverter converter = new CurrencyConverter();

        System.out.println("========================================================================================================================");
        System.out.print("Введите команду. Список команд:\n1) \'.\' - Остановка программы\n2) \'c (ENG)\' - Конвертация\nКоманда: ");
        comand = scanner.nextLine();

        while(!(comand.equals(".")) && !(comand.equals("c"))){
            System.out.println("\nНеверная команда, попробуйте ещё раз.");
            System.out.print("Введите команду. Список команд:\n1) \'.\' - Остановка программы\n2) \'c (ENG)\' - Конвертация\nКоманда: ");
            comand = scanner.nextLine();
        }

        while(continuation){

            if(comand.equals(".")){
                continuation = false;
                System.out.println("\nСпасибо, что использовали наш конвертер");
                System.out.println("========================================================================================================================");
            }

            else{
                System.out.print("\nВведите сумму: ");
                value = scanner.nextDouble();

                while(value < 0){
                    System.out.print("\nСумма должна быть неотрицательной. Попробуйте ещё раз: ");
                    value = scanner.nextDouble();
                }

                System.out.println("\nДоступные валюты:\nRUB, USD, EUR, JPY, CHY\n");
                System.out.print("Введите текущую валюту: ");
                scanner.nextLine();
                currencyWeHave = scanner.nextLine();

                while(!(Arrays.asList(lstOfCurrency).contains(currencyWeHave))){
                    System.out.print("\nТакой валюты нет в доступный, попробуйте ещё раз: ");
                    currencyWeHave = scanner.nextLine();
                }

                System.out.print("\nВведите новую валюту: ");
                currencyWeWant = scanner.nextLine();

                while(!(Arrays.asList(lstOfCurrency).contains(currencyWeWant))){
                    System.out.print("\nТакой валюты нет в доступный, попробуйте ещё раз: ");
                    currencyWeWant = scanner.nextLine();
                }

                converter.setValue(value);
                converter.setCurrencyWeHave(currencyWeHave);
                converter.setCurrencyWeWant(currencyWeWant);

                String answer = converter.converter();
                System.out.printf("\nИзначальная сумма в новой валюте: %s\n", answer);
                System.out.println("========================================================================================================================");
                System.out.println("\n\n\n\n\n\n\n\n\n\n");


                System.out.println("========================================================================================================================");
                System.out.print("Введите команду. Список команд:\n1) \'.\' - Остановка программы\n2) \'c (ENG)\' - Конвертация\nКоманда: ");
                comand = scanner.nextLine();

                while(!(comand.equals(".")) && !(comand.equals("c"))){
                    System.out.println("\nНеверная команда, попробуйте ещё раз.");
                    System.out.print("Введите команду. Список команд:\n1) \'.\' - Остановка программы\n2) \'c (ENG)\' - Конвертация\nКоманда: ");
                    comand = scanner.nextLine();
                }
            }
        }
    }
}
