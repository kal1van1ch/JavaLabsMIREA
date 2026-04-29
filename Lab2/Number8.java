package Lab2;
import java.util.Scanner;
import java.util.Arrays;

public class Number8 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter len of new array: ");
        int lenOfArray = s.nextInt();
        while(lenOfArray <= 0){
            System.out.println("Length must be positive, try again");
            System.out.print("Enter len of new array: ");
            lenOfArray = s.nextInt();
        }

        s.nextLine(); //очистка буфера

        String[] arr = new String[lenOfArray];
        for(int i = 0; i < lenOfArray; i++){
            arr[i] = s.nextLine();
        }

        int check = lenOfArray / 2;
        int step = 0;

        if(lenOfArray == 1){
            System.out.println(Arrays.toString(arr));
        }

        else if(lenOfArray == 2){
            String temp = arr[0];
            arr[0] = arr[1];
            arr[1] = temp;
            System.out.println(Arrays.toString(arr));
        }

        else{
            while(step < check){
                String tempForWhile = arr[lenOfArray - 1 - step];
                arr[lenOfArray - 1 - step] = arr[step];
                arr[step] = tempForWhile;
                step += 1;
            }
            System.out.println(Arrays.toString(arr));
        }
    }
}
