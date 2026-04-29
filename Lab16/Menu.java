package Lab16;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Menu extends JFrame{

    private JTextArea textArea;

    public Menu() {
        super("Изменение цвета и шрифта");
        setSize(500, 500);

        textArea = new JTextArea();
        textArea.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();

        JMenu colorMenu = new JMenu("Цвет");
        JMenuItem blue = new JMenuItem("Синий");
        JMenuItem red = new JMenuItem("Красный");
        JMenuItem black = new JMenuItem("Черный");

        blue.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               textArea.setForeground(Color.BLUE);
           }
       });
        red.addActionListener(new ActionListener() {
              @Override
              public void actionPerformed(ActionEvent e) {
                  textArea.setForeground(Color.RED);
              }
        });
        black.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setForeground(Color.BLACK);
            }
        });

        colorMenu.add(blue);
        colorMenu.add(red);
        colorMenu.add(black);

        JMenu fontMenu = new JMenu("Шрифт");
        JMenuItem times = new JMenuItem("Times New Roman");
        JMenuItem sans = new JMenuItem("MS Sans Serif");
        JMenuItem courier = new JMenuItem("Courier New");

        times.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setFont(new Font("Times New Roman", Font.PLAIN, 16));
            }
        });

        sans.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setFont(new Font("MS Sans Serif", Font.PLAIN, 16));
            }
        });

        courier.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setFont(new Font("Courier New", Font.PLAIN, 16));
            }
        });

        fontMenu.add(times);
        fontMenu.add(sans);
        fontMenu.add(courier);

        menuBar.add(colorMenu);
        menuBar.add(fontMenu);
        setJMenuBar(menuBar);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}

