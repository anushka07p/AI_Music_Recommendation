import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class UI {

    JFrame frame;
    JComboBox<String> moodBox;
    JButton recommendButton;
    JTextArea resultArea;

    public UI() {

        frame = new JFrame("AI Music Recommender");
        frame.setSize(520, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.BLACK);

        JLabel title = new JLabel("🎵 AI Music Recommender", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(255, 105, 180));

        JPanel moodPanel = new JPanel();
        moodPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        moodPanel.setBackground(Color.BLACK);

        JLabel moodLabel = new JLabel("Select Mood:");
        moodLabel.setForeground(Color.WHITE);
        moodLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        String[] moods = {"Happy 😊", "Sad 😢", "Chill 😌", "Energetic 🔥"};
        moodBox = new JComboBox<>(moods);
        moodBox.setPreferredSize(new Dimension(160, 28));

        recommendButton = new JButton("Recommend Songs");
        recommendButton.setFocusPainted(false);
        recommendButton.setBackground(new Color(255, 20, 147));
        recommendButton.setForeground(Color.WHITE);
        recommendButton.setFont(new Font("Arial", Font.BOLD, 13));

        moodPanel.add(moodLabel);
        moodPanel.add(moodBox);
        moodPanel.add(recommendButton);

        resultArea = new JTextArea(12, 40);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        resultArea.setBackground(new Color(25, 25, 25));
        resultArea.setForeground(Color.WHITE);
        resultArea.setBorder(BorderFactory.createLineBorder(new Color(255, 105, 180)));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setPreferredSize(new Dimension(480, 250));  // ✅ SIZE FIX

        recommendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String selectedMood = (String) moodBox.getSelectedItem();
                String mood = selectedMood.split(" ")[0];

                List<String> songs = RecommendationEngine.recommendSongs(mood);

                resultArea.setText("Recommended Songs:\n\n");

                for (String song : songs) {
                    resultArea.append("• " + song + "\n");
                }
            }
        });

        panel.add(title, BorderLayout.NORTH);
        panel.add(moodPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);   // ✅ stays SOUTH but bigger

        frame.add(panel);
        frame.setVisible(true);
    }
}