package Lab3;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;


public class CurrencyConverter {
    public double value = 0.0;
    public String currencyWeHave = "RUB";
    public String currencyWeWant = "USD";

    //RUB, USD, EUR, YEN, UAN
    private final Map<String, double[]> amountOfMoneyInCurrency = Map.of(
            "RUB", new double[]{1.0, 0.012, 0.01, 1.75, 0.085},
            "USD", new double[]{84.38, 1.0, 0.85, 147.65, 7.12},
            "EUR", new double[]{99.33, 1.17, 1.0, 173.21, 8.36},
            "JPY", new double[]{0.5728, 0.0068, 0.0058, 1.0, 0.048},
            "CNY", new double[]{11.83, 0.1404, 0.1197, 20.73, 1.0}
    );

    private final Map<String, Integer> indexesOfCurrency = Map.of(
            "RUB", 0,
            "USD", 1,
            "EUR", 2,
            "JPY", 3,
            "CNY", 4
    );

    private final Map<String, Locale> mapForLocale = Map.of(
            "RUB", new Locale("ru", "RU"),
            "USD", new Locale("en", "US"),
            "EUR", new Locale("fr", "FR"),
            "JPY", new Locale("ja", "JP"),
            "CNY", new Locale("zh", "CN")
    );

    public CurrencyConverter(double value, String currencyWeHave, String currencyWeWant){
        this.value = value;
        this.currencyWeHave = currencyWeHave;
        this.currencyWeWant = currencyWeWant;
    }

    public CurrencyConverter(){}

    public void setValue(double value){
        this.value = value;
    }

    public void setCurrencyWeHave(String currencyWeHave){
        this.currencyWeHave = currencyWeHave;
    }

    public void setCurrencyWeWant(String currencyWeWant){
        this.currencyWeWant = currencyWeWant;
    }

    public String converter(){
        Locale locale = mapForLocale.get(currencyWeWant);
        NumberFormat currency = NumberFormat.getCurrencyInstance(locale);
        double[] arrayForWork = amountOfMoneyInCurrency.get(currencyWeHave);
        int indexForWork = indexesOfCurrency.get(currencyWeWant);
        double answer = value * arrayForWork[indexForWork];
        return currency.format(answer);
    }
}
