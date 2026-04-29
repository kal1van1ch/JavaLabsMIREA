package Lab24;

public class Complex {

    protected double real;
    protected double imag;

    public Complex(){
        this.real = 0.0;
        this.imag = 0.0;
    }

    public Complex(double real, double imag){
        this.real = real;
        this.imag = imag;
    }

    @Override
    public String toString(){
        return String.format("%.2f + %.2fi", real, imag);
    }

    public void add(Complex num){
        this.real = this.real + num.real;
        this.imag = this.imag + num.imag;
    }

    public void sub(Complex num){
        this.real = this.real - num.real;
        this.imag = this.imag - num.imag;
    }

    public void mult(Complex num){
        double copyReal = this.real;
        double copyImag = this.imag;

        this.real = (copyReal * num.real) - (copyImag * num.imag);
        this.imag = (copyReal * num.imag) + (copyImag * num.real);
    }

    public void div(Complex num){

        if(num.real == 0 && num.imag == 0){
            throw new ArithmeticException("Нельзя делить на 0");
        }

        double copyReal = this.real;
        double copyImag = this.imag;
        double bottomNumber = Math.pow(num.real, 2) + Math.pow(num.imag, 2);

        this.real = ((copyReal * num.real) + (copyImag * num.imag)) / bottomNumber;
        this.imag = ((copyImag * num.real) - (copyReal * num.imag)) / bottomNumber;
    }

    public void getAbs(){
        System.out.println(Math.pow(this.real, 2) + Math.pow(this.imag, 2));
    }
}
