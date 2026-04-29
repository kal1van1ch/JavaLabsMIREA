package Lab11;
import java.util.ArrayList;
import java.util.LinkedList;


public class ToKnowTheTime {

    private ArrayList<Integer> array = new ArrayList<Integer>();
    private LinkedList<Integer> linked = new LinkedList<>();
    private final int FINAL = 1_000_000;
    private final int TRANSLATETOMS = 100_000;

    public void setLinked() {

        for(int i = 0; i < FINAL * 1.5; i++){
            linked.add(i);
        }
    }

    public void setArray() {

        for(int i = 0; i < FINAL * 1.5; i++){
            array.add(i);
        }
    }

    public void addInlinkedList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            linked.add(i);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время добавления в конец в LinkedList: %dms\n", time);
    }

    public void addInArrayList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            array.add(i);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время добавления в конец в ArrayList: %dms\n", time);
    }

    public void addAtStartOfLinkedList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            linked.addFirst(i);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время добавления в начало LinkedList: %dms\n", time);
    }

    public void addAtStartOfArrayList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            array.add(0, i);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время добавления в начало ArrayList: %dms\n", time);
    }

    public void deleteFromLinkedList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            linked.removeLast();
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время удаления из конца LinkedList: %dms\n", time);
    }

    public void deleteFromArrayList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            array.remove(array.size() - 1);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время удаления из конца ArrayList: %dms\n", time);
    }

    public void deleteFromStartOfLinkedList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            linked.removeFirst();
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время удаления из начала LinkedList: %dms\n", time);
    }

    public void deleteFromStartOfArrayList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            array.remove(0);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время удаления из начала ArrayList: %dms\n", time);
    }

    public void addInMiddleOfLinkedList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            linked.add(linked.size() / 2, i);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время добавления в середину LinkedList: %dms\n", time);
    }

    public void addInMiddleOfArrayList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            array.add(array.size() / 2, i);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время добавления в середину ArrayList: %dms\n", time);
    }

    public void deleteFromMiddleOfLinkedList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
           linked.remove(linked.size() / 2);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время удаления из середины LinkedList: %dms\n", time);
    }

    public void deleteFromMiddleOfArrayList(){

        long start = System.nanoTime();

        for(int i = 0; i < FINAL; i++){
            array.remove(array.size() / 2);
        }

        long end = System.nanoTime();

        long time = (end - start) / TRANSLATETOMS;
        System.out.printf("Время удаления из середины ArrayList: %dms\n", time);
    }

    public void findInLinkedListByIndex(){

        long start = System.nanoTime();
        int elem = linked.get(FINAL / 2);
        long end = System.nanoTime();
        long time = (end - start) / TRANSLATETOMS;

        System.out.printf("Время поиска по индексу в LinkedList: %dms\n", time);
    }

    public void findInLinkedListByValue(){

        long start = System.nanoTime();
        boolean elem = linked.contains(100_000);
        if(elem){
            long end = System.nanoTime();
            long time = (end - start) / TRANSLATETOMS;
            System.out.printf("Время поиска по элементу в LinkedList: %dms\n", time);
        }
        else{
            System.out.println("Нет такого элемента");
            long end = System.nanoTime();
            long time = (end - start) / TRANSLATETOMS;
            System.out.printf("Время поиска по элементу в LinkedList: %dms\n", time);
        }

    }

    public void findInArrayListByIndex(){

        long start = System.nanoTime();
        int elem = array.get(FINAL / 2);
        long end = System.nanoTime();
        long time = (end - start) / TRANSLATETOMS;

        System.out.printf("Время поиска по индексу в ArrayList: %dms\n", time);
    }

    public void findInArrayListByValue(){

        long start = System.nanoTime();
        boolean elem = array.contains(100_000);
        if(elem){
            long end = System.nanoTime();
            long time = (end - start) / TRANSLATETOMS;
            System.out.printf("Время поиска по элементу в ArrayList: %dms\n", time);
        }
        else{
            System.out.println("Нет такого элемента");
            long end = System.nanoTime();
            long time = (end - start) / TRANSLATETOMS;
            System.out.printf("Время поиска по элементу в ArrayList: %dms\n", time);
        }

    }



}
