package Lab13;
import java.util.Arrays;
import java.util.ArrayList;


public class Address {

    private String country;
    private String region;
    private String city;
    private String street;
    private String home;
    private String corp;
    private String flat;

    public void delimitByComma(String address){

        String[] arrOfAddrress = address.trim().split(",");
        ArrayList<String> fullAddress = new ArrayList<>(Arrays.asList(null, null, null, null, null, null, null));

        for(int i = 0; i < arrOfAddrress.length; i++){
            fullAddress.set(i, arrOfAddrress[i].trim());
        }

        country = fullAddress.get(0);
        region = fullAddress.get(1);
        city = fullAddress.get(2);
        street = fullAddress.get(3);
        home = fullAddress.get(4);
        corp = fullAddress.get(5);
        flat = fullAddress.get(6);

        String answer = String.format(
                "Страна: %s\n" +
                "Регион: %s\n" +
                "Город: %s\n" +
                "Улица: %s\n" +
                "Дом: %s\n" +
                "Корпус: %s\n" +
                "Квартира: %s\n",
                country,
                region,
                city,
                street,
                home,
                corp,
                flat
        );

        System.out.println(answer);
    }

    public void delimitByDifferentSymbols(String address){

        String[] arrOfAddrress = address.trim().split("[.,;]");
        ArrayList<String> fullAddress = new ArrayList<>(Arrays.asList(null, null, null, null, null, null, null));

        for(int i = 0; i < arrOfAddrress.length; i++){
            fullAddress.set(i, arrOfAddrress[i].trim());
        }

        country = fullAddress.get(0);
        region = fullAddress.get(1);
        city = fullAddress.get(2);
        street = fullAddress.get(3);
        home = fullAddress.get(4);
        corp = fullAddress.get(5);
        flat = fullAddress.get(6);

        String answer = String.format(
                "Страна: %s\n" +
                "Регион: %s\n" +
                "Город: %s\n" +
                "Улица: %s\n" +
                "Дом: %s\n" +
                "Корпус: %s\n" +
                "Квартира: %s\n",
                country,
                region,
                city,
                street,
                home,
                corp,
                flat
        );

        System.out.println(answer);
    }
}
