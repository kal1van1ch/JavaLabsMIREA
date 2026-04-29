package Lab4;

public class PeriodsOfYear {

    public enum Season{
        SUMMER (25){
            @Override
            public String getDescription(){
                return "Тёплое время года";
            }
        },
        AUTUMN (10),
        WINTER (-25),
        SPRING (15)
        ;
        private final int temperature;
        private Season(int temperature){
            this.temperature = temperature;
        }
        public int getTemperature(){
            return this.temperature;
        }
        public String getDescription(){
            return "Холодное время года";
        }
    }

    public static void checkSeason(Season season){
        switch (season){
            case WINTER -> System.out.println("Я люблю зиму");
            case SPRING -> System.out.println("Я люблю весну");
            case SUMMER -> System.out.println("Я люблю лето");
            case AUTUMN -> System.out.println("Я люблю осень");
        }
    }

    public static void main(String[] args) {
        Season season = Season.SUMMER;
        System.out.println("My favourite season is " + Season.SUMMER + ", mean temperature is " + season.getTemperature() + "\n\n\n");
        checkSeason(season);
        System.out.println("\n\n");
        for(Season s: Season.values()){
            System.out.println("Season: " + s + ", mean temp: " + s.getTemperature() + "\nDescription: " + s.getDescription() + "\n");
        }
    }
}
