package Lab27;

public class HashMethod {

    protected String[][] tab;
    protected int size;
    protected int capacity;

    public HashMethod(int capacity){
        this.capacity = capacity;
    }

    private boolean isFull(){
        return size >= capacity;
    }

    public void hashtabInit(){
        this.tab = new String[capacity][2];
        this.size = 0;
    }

    public int hashtabHash(String row){
        int hash = 0;

        for(int i = 0; i < row.length(); i++){
            hash += (int) row.charAt(i);
        }
        return hash;
    }

    public void hashtabAdd(String elem){
        if(isFull()){
            throw new OutOfMemoryError("Таблица полна");
        }
        tab[size][0] = elem;
        tab[size++][1] = String.valueOf(hashtabHash(elem));
    }

    public void hashtabDelete(String elem){
        if(size == 0){
            throw new OutOfMemoryError("Таблица пуста");
        }

        int index = 0;
        while(tab[index][0] != null && !tab[index][0].equals(elem)){
            index++;
        }

        if(tab[index][0] == null){
            throw new OutOfMemoryError("Нет такого элемента");
        }
        else{
            tab[index][0] = null;
            tab[index][1] = null;
            if(index != capacity - 1){
                move(index);
            }
        }
    }

    public String hashtabLookUp(String elem){
        for(int i = 0; i < capacity; i++){
            if(tab[i][0] == null){
                throw new OutOfMemoryError(String.format("Элемента %s нет в таблице", elem));
            }
            if(tab[i][0].equals(elem)){
                return String.format("Элемент %s расположен на %d строке\n\n", elem, i + 1);
            }
        }
        throw new OutOfMemoryError(String.format("Элемента %s нет в таблице", elem));
    }

    private void move(int index){
        while(index != capacity - 1){
            tab[index][0] = tab[index + 1][0];
            tab[index][1] = tab[index + 1][1];
            index++;
        }
        tab[index][0] = null;
        tab[index][1] = null;
    }

    public void hashtabShow(){
        int index = 0;
        while(index < capacity){
            System.out.printf("%s : %s\n", tab[index][0], tab[index++][1]);
        }
        System.out.println("\n\n");
    }
}
