package Lab13;

public class Number4 {

    public static ShirtInfo convertToShirtInfo(String shirt){
        String[] splittedShirt = shirt.split(",");
        ShirtInfo sh = new ShirtInfo(splittedShirt[0], splittedShirt[1], splittedShirt[2], splittedShirt[3]);
        return sh;
    }

    public static void main(String[] args) {

        String[] shirts = new String[]{
                "S001,Black Polo Shirt,Black,XL",
                "S002,Black Polo Shirt,Black,L",
                "S003,Blue Polo Shirt,Blue,XL",
                "S004,Blue Polo Shirt,Blue,M",
                "S005,Tan Polo Shirt,Tan,XL",
                "S006,Black T-Shirt,Black,XL",
                "S007,White TShirt,White,XL",
                "S008,White T-Shirt,White,L",
                "S009,Green T-Shirt,Green,S",
                "S010,Orange T-Shirt,Orange,S",
                "S011,Maroon Polo Shirt,Maroon,S"
        };

        ShirtInfo[] shirt = new ShirtInfo[shirts.length];

        for (int i = 0; i < shirt.length; i++){
            ShirtInfo elem = convertToShirtInfo(shirts[i]);
            shirt[i] = elem;
        }

        for (int i = 0; i < shirt.length; i++){
            System.out.println(shirt[i].toString());
        }
    }
}
