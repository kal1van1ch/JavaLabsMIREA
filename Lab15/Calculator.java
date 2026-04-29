package Lab15;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Calculator extends JFrame{

    JTextField jta1 = new JTextField(10);
    JTextField jta2 = new JTextField(10);
    JButton button1 = new JButton("Найти сумму");
    JButton button2 = new JButton("Найти разность");
    JButton button3 = new JButton("Найти произведение");
    JButton button4 = new JButton("Найти частное");
    Font fnt = new Font("Times new roman",Font.BOLD,20);

    public Calculator(){
        super("Калькулятор");
        setLayout(new FlowLayout());
        setSize(200,300);

        add(new JLabel("1-е число"));
        add(jta1);
        add(new JLabel("2-е число"));
        add(jta2);
        add(button1);
        add(button2);
        add(button3);
        add(button4);

        button1.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent a){
                try{
                    double x1 = Double.parseDouble(jta1.getText().trim());
                    double x2 = Double.parseDouble(jta2.getText().trim());
                    JOptionPane.showMessageDialog(null, "Результат: " + (x1 + x2),"Ответ", JOptionPane.INFORMATION_MESSAGE);
                }catch(Exception e){
                    JOptionPane.showMessageDialog( null, "Неверно введённый формат чисел","Ответ", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        button2.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent a){
                try{
                    double x1 = Double.parseDouble(jta1.getText().trim());
                    double x2 = Double.parseDouble(jta2.getText().trim());
                    JOptionPane.showMessageDialog(null, "Результат: " + (x1 - x2),"Ответ", JOptionPane.INFORMATION_MESSAGE);
                }catch(Exception e){
                    JOptionPane.showMessageDialog( null, "Неверно введённый формат чисел","Ответ" ,JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        button3.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent a){
                try{
                    double x1 = Double.parseDouble(jta1.getText().trim());
                    double x2 = Double.parseDouble(jta2.getText().trim());
                    JOptionPane.showMessageDialog(null, "Результат: " + (x1 * x2),"Ответ", JOptionPane.INFORMATION_MESSAGE);
                }catch(Exception e){
                    JOptionPane.showMessageDialog( null, "Неверно введённый формат чисел","Ответ" ,JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        button4.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent a){
                try{
                    double x1 = Double.parseDouble(jta1.getText().trim());
                    double x2 = Double.parseDouble(jta2.getText().trim());
                    if(x2 != 0){
                        JOptionPane.showMessageDialog(null, "Результат: " + (x1 / x2),"Ответ", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else{
                        JOptionPane.showMessageDialog( null, "Делитель не может быть 0","Ответ", JOptionPane.ERROR_MESSAGE);
                    }
                }catch(Exception e){
                    JOptionPane.showMessageDialog( null, "Неверно введённый формат чисел","Ответ", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

}
