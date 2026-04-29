package Lab7;

public class ProcessStrings implements StrInterface{

    @Override
    public int amountOfSymbols(String row) {
        return row.length();
    }

    @Override
    public String newRow(String row) {
        StringBuilder answer = new StringBuilder();
        for(int i = 0; i < row.length(); i += 2){
            answer.append(row.charAt(i));
        }
        return answer.toString();
    }

    @Override
    public String reverse(String row) {
        StringBuilder reversedStr = new StringBuilder(row);
        return reversedStr.reverse().toString();
    }
}
