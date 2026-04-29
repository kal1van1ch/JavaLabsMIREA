package Lab12;
import javax.swing.*;
import java.awt.*;
import java.util.Random;


public class DrawFigures extends JFrame {

    public DrawFigures(){
        setSize(800, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
        Random r = new Random();
        int[] ind = new int[]{0,1, 2, 3};

        for(int i = 0; i < 20; i++){

            int index = ind[r.nextInt(ind.length)];
            int radius = r.nextInt(50);
            int width = r.nextInt(50);
            int height = r.nextInt(400);

            if(index == 0){

                Shape figure = new Circle(
                        new int[]{r.nextInt(700), r.nextInt(700)},
                        new int[]{radius, radius},
                        new int[]{r.nextInt(256), r.nextInt(256), r.nextInt(256)}
                );

                g.setColor(new Color(figure.color[0], figure.color[1], figure.color[2]));

                g.fillOval(
                        figure.position[0],
                        figure.position[1],
                        figure.size[0],
                        figure.size[1]
                );
            }

            else if(index == 1){

                Shape figure = new Square(
                        new int[]{r.nextInt(700), r.nextInt(700)},
                        new int[]{width, width},
                        new int[]{r.nextInt(256), r.nextInt(256), r.nextInt(256)}
                );

                g.setColor(new Color(figure.color[0], figure.color[1], figure.color[2]));

                g.fillRect(
                        figure.position[0],
                        figure.position[1],
                        figure.size[0],
                        figure.size[1]
                );
            }

            else if(index == 2){
                Shape figure = new Traingle(
                        new int[]{r.nextInt(600), r.nextInt(600), r.nextInt(600)},
                        new int[]{r.nextInt(600), r.nextInt(600), r.nextInt(600)},
                        3,
                        new int[]{r.nextInt(256), r.nextInt(256), r.nextInt(256)}
                );

                g.setColor(new Color(figure.color[0], figure.color[1], figure.color[2]));

                g.fillPolygon(
                        figure.position,
                        figure.yCoordinate,
                        figure.amountOfTopics
                );
            }

            else{
                Shape figure = new Rectangle(
                        new int[]{r.nextInt(700), r.nextInt(700)},
                        new int[]{width, height},
                        new int[]{r.nextInt(256), r.nextInt(256), r.nextInt(256)}
                );

                g.setColor(new Color(figure.color[0], figure.color[1], figure.color[2]));

                g.fillRect(
                        figure.position[0],
                        figure.position[1],
                        figure.size[0],
                        figure.size[1]
                );
            }
        }
    }
}
