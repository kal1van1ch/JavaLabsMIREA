package Lab13;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;


class PrettyRow{
    public static StringBuilder getLine(StringBuilder wordsLine) {
        if (wordsLine.isEmpty())
            return new StringBuilder();

        String[] words = wordsLine.toString().trim().split("\\s+");
        List<String> list = new ArrayList<>(Arrays.asList(words));

        for (int i = 0; i < list.size(); i++) {
            List<String> temp = new ArrayList<>(list);
            StringBuilder result = shaker(temp.get(i), temp);
            if (result.toString().split(" ").length == words.length)
                return result;
        }

        return shaker(list.get(0), list);
    }

    private static StringBuilder shaker(String start, List<String> words) {
        StringBuilder sb = new StringBuilder(start);
        words.remove(start);
        String current = start;

        boolean found;
        do {
            found = false;
            for (int i = 0; i < words.size(); i++) {
                String next = words.get(i);
                char last = Character.toLowerCase(current.charAt(current.length() - 1));
                char first = Character.toLowerCase(next.charAt(0));

                if (last == first) {
                    sb.append(" ").append(next);
                    current = next;
                    words.remove(i);
                    found = true;
                    break;
                }
            }
        } while (found && !words.isEmpty());

        return sb;
    }
}


