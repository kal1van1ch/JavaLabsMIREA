package Lab21;
import java.util.List;
import java.util.Arrays;

public class Converter<T> {
    public <T> List<T> converter(T[] arr){
        return Arrays.asList(arr);
    }
}
