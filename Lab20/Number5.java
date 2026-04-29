package Lab20;

public class Number5 {
    public static void main(String[] args) {
        Matrix<Integer> mat1 = new Matrix<>(Integer.class, 2, 3, 3, 2);
//        Matrix<Double> mat2 = new Matrix<>(Double.class, 2,2,2,2);
//        Matrix<String> mat3 = new Matrix<>(String.class, 2,2,2,2);

        mat1.createMatrix();
        mat1.showMatrix();
        mat1.sumMatrix();
        mat1.difMatrix();
        mat1.multMatrix();

//        mat2.createMatrix();
//        mat2.showMatrix();
//        mat2.sumMatrix();
//        mat2.difMatrix();
//        mat2.multMatrix();

//        mat3.createMatrix();
//        mat3.sumMatrix();
    }
}
