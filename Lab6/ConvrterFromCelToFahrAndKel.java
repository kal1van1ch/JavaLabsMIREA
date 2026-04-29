package Lab6;

public class ConvrterFromCelToFahrAndKel implements Convertable {

    private double celcium = 0.0;

    public ConvrterFromCelToFahrAndKel(double celcium){
        this.celcium = celcium;
    }

    public void setCelcium(double celcium) {
        this.celcium = celcium;
    }

    @Override
    public void convert(){
        double fahr = celcium * 1.8 + 32;
        double kel = celcium + 273;
        System.out.printf("Celcium: %.2f C\nFahrenheit: %.2f F\nKelvin: %.2f K\n\n", celcium, fahr, kel);
    }
}
