package Lab22;
import java.util.Stack;


public class StackForCalculator {

    public void calculate(String example){
        System.out.println(polishDaunCalculator(example));
    }

    private double polishDaunCalculator(String example) throws ArithmeticException {

        Stack<Double> stack = new Stack<>();

        for(var c: example.split(" ")){

            if(c.equals("+")){
                double num2 = stack.pop();
                double num1 = stack.pop();
                stack.push(num1 + num2);
            }

            else if(c.equals("-")){
                double num2 = stack.pop();
                double num1 = stack.pop();
                stack.push(num1 - num2);
            }

            else if(c.equals("*")){
                double num2 = stack.pop();
                double num1 = stack.pop();
                stack.push(num1 * num2);
            }

            else if(c.equals("/")){
                double num2 = stack.pop();
                if(num2 == 0){
                    throw new ArithmeticException("Не может быть нулём");
                }
                double num1 = stack.pop();
                stack.push(num1 / num2);
            }

            else {
                try {
                    double number = Double.parseDouble(c);
                    stack.push(number);
                } catch (NumberFormatException e) {
                    throw new NumberFormatException();
                }
            }
        }

        if(stack.size() != 1){
            System.out.println("Ошибка в ведённых изначально данных");
            return -1;
        }

        return stack.pop();
    }
}
