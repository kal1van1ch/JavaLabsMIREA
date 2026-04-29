package Lab3;

public class ClassesAndWrappers {
    public static void main(String[] args) {

        Double number = 14.88;
        System.out.printf("Objects of \"Double\" class: %.2f\n\n\n", number);

        String stringNumber = "4.20";
        double numFromString = Double.parseDouble(stringNumber);
        System.out.printf("Double number from String: %.2f\n\n\n", numFromString);

        Double numForTransformation = 5.2;
        byte num1 = numForTransformation.byteValue();
        short num2 = numForTransformation.shortValue();
        int num3 = numForTransformation.intValue();
        long num4 = numForTransformation.longValue();
        float num5 = numForTransformation.floatValue();
        double num6 = numForTransformation.doubleValue();
        System.out.println("From Double to byte: " + num1);
        System.out.println("From Double to short: " + num2);
        System.out.println("From Double to int: " + num3);
        System.out.println("From Double to long: " + num4);
        System.out.println("From Double to float: " + num5);
        System.out.println("From Double to double: " + num6);
        System.out.print("\n\n");

        Double numOfDoubleWrapperForPrint = 0.666;
        System.out.printf("Num of Double wrapper for print: %.3f\n\n\n", numOfDoubleWrapperForPrint);

        String d = Double.toString(3.14);
        System.out.printf("Literal double type to String: %s", d);
    }
}
