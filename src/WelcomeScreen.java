import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WelcomeScreen {

    JFrame frame;

    public WelcomeScreen() {

        frame = new JFrame("Welcome");
        frame.setSize(520, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.BLACK);

        JLabel title = new JLabel("AI Music Recommender", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(255, 105, 180));

        JLabel subtitle = new JLabel("Smart Mood-Based Song Suggestions", JLabel.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.WHITE);

        JButton startButton = new JButton("Start");
        startButton.setFocusPainted(false);
        startButton.setBackground(new Color(255, 20, 147));
        startButton.setForeground(Color.WHITE);
        startButton.setFont(new Font("Arial", Font.BOLD, 14));
        startButton.setPreferredSize(new Dimension(120, 35));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(3, 1, 0, 10));
        centerPanel.setBackground(Color.BLACK);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.add(startButton);

        centerPanel.add(title);
        centerPanel.add(subtitle);
        centerPanel.add(buttonPanel);

        panel.add(centerPanel, BorderLayout.CENTER);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new UI();
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}