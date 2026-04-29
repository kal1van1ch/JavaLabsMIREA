package Lab20;
import java.util.concurrent.ThreadLocalRandom;


public class Matrix<T extends Number>{

    protected int row1;
    protected int col1;
    protected int row2;
    protected int col2;
    protected Class<T> type;
    protected Number[][] mat1;
    protected Number[][] mat2;

    public Matrix(Class<T> type, int row1, int col1, int row2, int col2){
        this.type = type;
        this.row1 = row1;
        this.col1 = col1;
        this.row2 = row2;
        this.col2 = col2;

        checkIfNull();
    }

    public void createMatrix(){
        mat1 = new Number[row1][];
        mat2 = new Number[row2][];

        for(int i = 0; i < row1; i++){
            mat1[i] = new Number[col1];
        }

        for(int i = 0; i < row2; i++){
            mat2[i] = new Number[col2];
        }

        fillMatrix(mat1, mat2);
    }

    public void sumMatrix(){
        if(row1 != row2 || col1 != col2){
            System.out.println("Невозможно сложить");
            System.out.println("\n\n");
            return;
        }

        Number[][] c = new Number[row1][col1];
        for(int i = 0; i < row1; i++){
            for(int j = 0; j < col1; j++){
                 c[i][j] = mat1[i][j].doubleValue() + mat2[i][j].doubleValue();
            }
        }

        printAnswer(c);
    }

    public void difMatrix(){
        if(row1 != row2 || col1 != col2){
            System.out.println("Невозможно найти разность");
            System.out.println("\n\n");
            return;
        }

        Number[][] c = new Number[row1][col1];
        for(int i = 0; i < row1; i++){
            for(int j = 0; j < col1; j++){
                c[i][j] = mat1[i][j].doubleValue() - mat2[i][j].doubleValue();
            }
        }

        printAnswer(c);
    }

    public void multMatrix(){
        if(col1 != row2){
            System.out.println("Невозможно умножить");
            System.out.println("\n\n");
            return;
        }

        Number[][] c = new Number[row1][col2];

        for(int i = 0; i < row1; i++){
            for(int j = 0; j < col2; j++){
                double sum = 0;
                for(int k = 0; k < col1; k++){
                    sum +=  mat1[i][k].doubleValue() * mat2[k][j].doubleValue();
                }
                c[i][j] = sum;
            }
        }

        printAnswer(c);
    }

    public void showMatrix(){
        for(int i = 0; i < row1; i++){
            for(int j = 0; j < col1; j++){
                System.out.printf("%.2f\t", mat1[i][j]);;
            }
            System.out.println();
        }
        System.out.println();
        for(int i = 0; i < row2; i++){
            for(int j = 0; j < col2; j++){
                System.out.printf("%.2f\t", mat2[i][j]);;
            }
            System.out.println();
        }
        System.out.println("\n\n");
    }

    public void printAnswer(Number[][] c){
        for(int i = 0; i < c.length; i++){
            for(int j = 0; j < c[0].length; j++){
                System.out.printf("%.2f\t", c[i][j]);;
            }
            System.out.println();
        }
        System.out.println("\n\n");
    }

    private void fillMatrix(Number[][] mat1, Number[][]mat2){
        for(int i = 0; i < row1; i++){
            for(int j = 0; j < col1; j++){
                mat1[i][j] = type == Integer.class? ThreadLocalRandom.current().nextInt(0, 11) : ThreadLocalRandom.current().nextDouble(0.0, 10.0);
            }
        }

        for(int i = 0; i < row2; i++){
            for(int j = 0; j < col2; j++){
                mat2[i][j] = type == Integer.class? ThreadLocalRandom.current().nextInt(0, 11) : ThreadLocalRandom.current().nextDouble(0.0, 10.0);
            }
        }
    }

    public void checkIfNull(){
        if(row1 <= 0 || col1 <= 0 || row2 <= 0 || col2 <= 0){
            throw new NullParamsException("Параметр не может быть меньше 0\n\n\n");
        }
    }
}
