import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Statistics extends JFrame {
    private String username;
    private QuizManager manager;

    public Statistics(String username, QuizManager manager) {
        this.username = username;
        this.manager = manager;

        setTitle("Statistics - " + username);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        User user = manager.getUser(username);
        JLabel totalScoreLabel = new JLabel("Total Score: " + (user != null ? user.getTotalScore() : 0));
        totalScoreLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        mainPanel.add(totalScoreLabel, BorderLayout.NORTH);

        List<Result> userResults = manager.getResultsByUser(username);
        String[] columnNames = {"Concept", "Score", "Total", "Accuracy"};
        String[][] data = new String[userResults.size()][4];

        for (int i = 0; i < userResults.size(); i++) {
            Result r = userResults.get(i);
            data[i][0] = r.getConcept();
            data[i][1] = String.valueOf(r.getScore());
            data[i][2] = String.valueOf(r.getTotalQuestions());
            data[i][3] = String.format("%.2f%%", r.getAccuracy());
        }

        JTable table = new JTable(data, columnNames);
        table.setEnabled(false);
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JButton backBtn = new JButton("Back to Dashboard");
        backBtn.addActionListener(e -> dispose());
        mainPanel.add(backBtn, BorderLayout.SOUTH);

        add(mainPanel);
    }
}
