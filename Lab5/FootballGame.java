package Lab5;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class FootballGame {

    private int milanGoals = 0;
    private int madridGoals = 0;

    private void updatedInfo(JLabel result, JLabel lastScorer, JLabel winner, String team){
        result.setText("Result: " + milanGoals + " X " + madridGoals);
        lastScorer.setText("Last Scorrer: " + team);
        if(milanGoals > madridGoals) {
            winner.setText("Winner: AC Milan");
        }
        else if(milanGoals < madridGoals){
            winner.setText("Winner: Real Madrid");
        }
        else{
            winner.setText("Winner: DRAW");
        }
    }

    public void tester(){
        JFrame frame = new JFrame("Footballchic");
        frame.setSize(600, 600);

        JPanel panel = new JPanel();
        panel.setBackground(Color.GRAY);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.GRAY);

        JButton milan = new JButton("AC Milan");
        milan.setPreferredSize(new Dimension(200, 30));
        JButton madrid = new JButton("Real Madrid");
        madrid.setPreferredSize(new Dimension(200, 30));

        JLabel result = new JLabel("Result: 0 X 0", SwingConstants.CENTER);
        JLabel lastScorer = new JLabel("Last Scorer: N/A", SwingConstants.CENTER);
        JLabel winner = new JLabel("Winner: DRAW", SwingConstants.CENTER);

        panel.add(milan);
        panel.add(madrid);

        result.setAlignmentX(Component.CENTER_ALIGNMENT);
        lastScorer.setAlignmentX(Component.CENTER_ALIGNMENT);
        winner.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(panel);
        mainPanel.add(result);
        mainPanel.add(lastScorer);
        mainPanel.add(winner);
        mainPanel.add(Box.createVerticalGlue());

        frame.add(mainPanel);

        milan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                milanGoals++;
                updatedInfo(result, lastScorer, winner, "AC Milan");
            }
        });

        madrid.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                madridGoals++;
                updatedInfo(result, lastScorer, winner, "Real Madrid");
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
