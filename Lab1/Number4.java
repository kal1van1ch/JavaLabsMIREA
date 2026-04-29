package Lab1;

import java.util.Scanner;


public class Number4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int[] arr = new int[5];
        int index = 0;
        int sum = 0;
        int maxElem, minElem;
        int arrLength = arr.length;

        System.out.println("Enter 5 numbers:");
        while(index != arrLength){
            arr[index] = scan.nextInt();
            index += 1;
        }

        index = 0;

        while(index != arrLength){
            sum += arr[index];
            index += 1;
        }

        index = 0;
        maxElem = arr[0];
        minElem = arr[0];

        while(index != arrLength){
            maxElem = Math.max(maxElem, arr[index]);
            minElem = Math.min(minElem, arr[index]);
            index += 1;
        }
        System.out.printf("Summa: %d\nMax element: %d\nMin element: %d\n", sum, maxElem, minElem);


    }
}
