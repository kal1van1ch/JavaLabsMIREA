package Lab26;
import java.util.Arrays;
import java.util.Stack;


public class Number1 {

    public static void invert(int[] arr){
        Stack<Integer> s = new Stack<>();
        for(int i: arr){
            s.push(i);
        }
        for(int i = 0; i < arr.length; i++){
            arr[i] = s.pop();
        }
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5};
        invert(arr);
        System.out.println(Arrays.toString(arr));
    }
}
