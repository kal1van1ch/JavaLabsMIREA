package Lab13;

public class ShirtInfo {

    protected String number;
    protected String description;
    protected String color;
    protected String size;

    public ShirtInfo(String number, String description, String color, String size){
        this.number = number;
        this.description = description;
        this.color = color;
        this. size = size;
    }

    @Override
    public String toString(){
        String answer = String.format("Номер: %s\nОписание: %s\nЦвет: %s\nРазмер: %s\n",
                number,
                description,
                color,
                size
        );

        return answer;
    }
}
