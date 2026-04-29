package Lab3;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Arrays;
import java.lang.reflect.Array;
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class MathAndRandom {
    public static void main(String[] args) {
        //number 1
//        Random random = new Random();
//        double[] arrayForRandomRandom = (double[]) Array.newInstance(double.class, 5);
//        double[] arrayForMathRandom = (double[]) Array.newInstance(double.class, 5);
//
//        for(int i = 0; i < Array.getLength(arrayForRandomRandom); i++){
//            arrayForRandomRandom[i] = random.nextDouble(10);
//        }
//
//        for(int i = 0; i < Array.getLength(arrayForMathRandom); i++){
//            arrayForMathRandom[i] = Math.random() * (10);
//        }
//
//        System.out.println("Array with Random random: " + Arrays.toString(arrayForRandomRandom));
//        Arrays.sort(arrayForRandomRandom);
//        System.out.println("Sorted array with Random random: " + Arrays.toString(arrayForRandomRandom));
//        System.out.println("Array with Math random: " + Arrays.toString(arrayForMathRandom));
//        Arrays.sort(arrayForMathRandom);
//        System.out.println("Sorted array with Math random: " + Arrays.toString(arrayForMathRandom));




        //number 3
//        int[] arr = ThreadLocalRandom.current().ints(4, 10, 100).toArray();
//        System.out.println(Arrays.toString(arr));
//        boolean check = true;
//        for(int i = 0; i < 3; i++){
//            if(arr[i + 1] <= arr[i]){
//                check = false;
//                break;
//            }
//        }
//        String answer = check ? "Массив является строго возрастающей последовательностью" : "Массив не является строго возрастающей последовательностью";
//        System.out.println(answer);




        //number 4
        Scanner s = new Scanner(System.in);
        System.out.print("Введите целое число - длину массива больше 0: ");
        int n = s.nextInt();
        while(n <= 0){
            System.out.print("Введите число заново: ");
            n = s.nextInt();
        }
        int[] array = ThreadLocalRandom.current().ints(n, 0, n + 1).toArray();
        System.out.println("Array with random numbers from 0 to n: " + Arrays.toString(array));
        ArrayList<Integer> newArray = new ArrayList<>();

        for(Integer i: array){
            if(i % 2 == 0){
                newArray.add(i);
            }
        }
        Object answer = newArray.size() > 0 ? "New array only with even numbers: " + newArray : "No even numbers";
        System.out.println(answer);
    }
}
