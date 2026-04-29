package Lab5;
import javax.swing.*;


public class PhotoFromPath {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Picture");

        JLabel label = new JLabel(new ImageIcon(args[0]));

        frame.add(label);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
