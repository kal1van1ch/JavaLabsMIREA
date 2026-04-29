package Lab13;

public class PointsNumber1 {

    private String str;

    //пункт 1
    public void newStr(String str){
        this.str = str;
    }

    //пункт 2
    public void printLastElem(){
        System.out.println(str.charAt(str.length() - 1));
    }

    //пункт 3
    public void endsWith(String symbols){
        if(str.endsWith(symbols)){
            System.out.printf("Заканчивается на %s\n", symbols);
            return;
        }
        System.out.printf("Не заканчивается на %s\n", symbols);
    }

    //пункт 4
    public void startsWith(String symbols){
        if(str.startsWith(symbols)){
            System.out.printf("Начинается на %s\n", symbols);
            return;
        }
        System.out.printf("Не начинается на %s\n", symbols);
    }

    //пункт 5
    public void contains(String symbols){
        if(str.contains(symbols)){
            System.out.printf("Строка содержит %s\n", symbols);
            return;
        }
        System.out.printf("Строка не содержит %s\n", symbols);
    }

    public void findPosition(String symbols){
        if(str.contains(symbols)){
            int index = str.indexOf(symbols);
            System.out.printf("Строка %s находится на позиции %d\n", symbols, index);
            return;
        }
        System.out.println("Нет такой подстроки");
    }

    public void replaceSymbols(String old, String newSymbol){
        str = str.replace(old, newSymbol);
        System.out.printf("Новая строка: %s\n", str);
        str = str.replace(newSymbol, old);
    }

    public void goToUpperCase(){
        System.out.println(str.toUpperCase());
    }

    public void goToLowerCase(){
        System.out.println(str.toLowerCase());
    }

    public void cutString(){

        String symbols = "Java";

        if(str.contains(symbols)){
            int startIndex = str.indexOf(symbols);
            int endIndex = symbols.length() + startIndex;
            System.out.println(str.substring(startIndex, endIndex));
            return;
        }
        System.out.println("Нет такой подстроки");
    }
}
