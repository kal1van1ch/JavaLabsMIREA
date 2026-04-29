package Lab12;
import javax.swing.*;
import java.awt.*;


public class DrawImages extends JFrame{
    Image[] images = {
            new ImageIcon("C:/Users/user/Documents/Java/MireaLabsJava/Lab12/photo1.jpg").getImage(),
            new ImageIcon("C:/Users/user/Documents/Java/MireaLabsJava/Lab12/photo2.jpg").getImage(),
            new ImageIcon("C:/Users/user/Documents/Java/MireaLabsJava/Lab12/photo3.jpg").getImage(),
            new ImageIcon("C:/Users/user/Documents/Java/MireaLabsJava/Lab12/photo4.jpg").getImage()
    };
    int index = 0;

    public DrawImages(){
        setSize(800, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        new Timer(1000, e -> { index = (index + 1) % images.length; repaint(); }).start();
    }

    public void paint(Graphics g){
        super.paint(g);
        g.drawImage(images[index], 0, 0, this);
    }
}
