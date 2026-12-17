import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {
    private String username;
    private QuizManager manager;
    private JPanel contentPanel;

    public DashboardFrame(String username, QuizManager manager) {
        this.username = username;
        this.manager = manager;

        setTitle("Java Concept Quiz");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Header
        JLabel welcomeLabel = new JLabel("Welcome, " + username + "!");
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);

        // Content panel
        contentPanel = new JPanel(new BorderLayout());
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Footer with logout button
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        logoutBtn.addActionListener(e -> logout());
        footerPanel.add(logoutBtn);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Show main menu
        showMainMenu();
    }

    private void showMainMenu() {
        contentPanel.removeAll();

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        // Concepts Button
        JButton conceptsBtn = new JButton("Concepts");
        conceptsBtn.setFont(new Font("SansSerif", Font.PLAIN, 18));
        conceptsBtn.setPreferredSize(new Dimension(200, 100));
        conceptsBtn.setFocusPainted(false);
        conceptsBtn.addActionListener(e -> showConceptsView());
        gbc.gridx = 0;
        gbc.gridy = 0;
        menuPanel.add(conceptsBtn, gbc);

        // Leaderboard Button
        JButton leaderboardBtn = new JButton("Leaderboard");
        leaderboardBtn.setFont(new Font("SansSerif", Font.PLAIN, 18));
        leaderboardBtn.setPreferredSize(new Dimension(200, 100));
        leaderboardBtn.setFocusPainted(false);
        leaderboardBtn.addActionListener(e -> showLeaderboardView());
        gbc.gridx = 1;
        gbc.gridy = 0;
        menuPanel.add(leaderboardBtn, gbc);

        // Statistics Button
        JButton statisticsBtn = new JButton("Statistics");
        statisticsBtn.setFont(new Font("SansSerif", Font.PLAIN, 18));
        statisticsBtn.setPreferredSize(new Dimension(200, 100));
        statisticsBtn.setFocusPainted(false);
        statisticsBtn.addActionListener(e -> showStatisticsView());
        gbc.gridx = 2;
        gbc.gridy = 0;
        menuPanel.add(statisticsBtn, gbc);

        contentPanel.add(menuPanel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showConceptsView() {
        contentPanel.removeAll();

        JPanel conceptPanel = new JPanel();
        conceptPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        JLabel selectLabel = new JLabel("Select a Topic to Start Quiz:");
        selectLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        conceptPanel.add(selectLabel, gbc);

        String[] concepts = {"OOPS Basics", "Inheritance", "Polymorphism", "Abstraction",
                           "Encapsulation", "Exception Handling", "Collections", "Multithreading"};
        JComboBox<String> topicDropdown = new JComboBox<>(concepts);
        topicDropdown.setFont(new Font("SansSerif", Font.PLAIN, 14));
        topicDropdown.setPreferredSize(new Dimension(250, 35));
        gbc.gridx = 1;
        gbc.gridy = 0;
        conceptPanel.add(topicDropdown, gbc);

        JButton startBtn = new JButton("Start Quiz");
        startBtn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        startBtn.setPreferredSize(new Dimension(120, 35));
        startBtn.addActionListener(e -> {
            String selected = (String) topicDropdown.getSelectedItem();
            startQuiz(selected);
        });
        gbc.gridx = 2;
        gbc.gridy = 0;
        conceptPanel.add(startBtn, gbc);

        JButton backBtn = new JButton("Back to Menu");
        backBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        conceptPanel.add(backBtn, gbc);
        backBtn.addActionListener(e -> showMainMenu());

        contentPanel.add(conceptPanel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void startQuiz(String concept) {
        List<Question> conceptQuestions = manager.getQuestionsByConcept(concept);
        if (conceptQuestions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions available for " + concept);
            return;
        }
        new QuizFrame(username, concept, conceptQuestions, manager, this);
    }

    private void showStatisticsView() {
        contentPanel.removeAll();

        JPanel statsPanel = new JPanel(new BorderLayout());
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("My Statistics");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        statsPanel.add(titleLabel, BorderLayout.NORTH);

        User user = manager.getUser(username);
        List<Result> userResults = manager.getResultsByUser(username);

        String[] columnNames = {"Topic", "Score", "Total", "Accuracy"};
        String[][] data = new String[userResults.size()][4];

        for (int i = 0; i < userResults.size(); i++) {
            Result r = userResults.get(i);
            data[i][0] = r.getConcept();
            data[i][1] = String.valueOf(r.getScore());
            data[i][2] = String.valueOf(r.getTotalQuestions());
            data[i][3] = String.format("%.2f%%", r.getAccuracy());
        }

        JTable table = new JTable(data, columnNames) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setBackground(new Color(255, 192, 203));

        JScrollPane scrollPane = new JScrollPane(table);
        statsPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel totalScoreLabel = new JLabel("Total Score: " + (user != null ? user.getTotalScore() : 0));
        totalScoreLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        footerPanel.add(totalScoreLabel);
        
        JButton backBtn = new JButton("Back to Menu");
        backBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        backBtn.addActionListener(e -> showMainMenu());
        footerPanel.add(backBtn);
        
        statsPanel.add(footerPanel, BorderLayout.SOUTH);

        contentPanel.add(statsPanel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showLeaderboardView() {
        contentPanel.removeAll();

        JPanel leaderboardPanel = new JPanel(new BorderLayout());
        leaderboardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Leaderboard");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        leaderboardPanel.add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {"Rank", "Username", "Total Score"};
        String[][] data = getLeaderboardData();

        JTable table = new JTable(data, columnNames) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setBackground(new Color(144, 238, 144));

        JScrollPane scrollPane = new JScrollPane(table);
        leaderboardPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backBtn = new JButton("Back to Menu");
        backBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        backBtn.addActionListener(e -> showMainMenu());
        footerPanel.add(backBtn);
        
        leaderboardPanel.add(footerPanel, BorderLayout.SOUTH);

        contentPanel.add(leaderboardPanel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private String[][] getLeaderboardData() {
        List<User> allUsers = manager.getAllUsers();
        
        // Sort users by total score in descending order
        allUsers.sort((u1, u2) -> Integer.compare(u2.getTotalScore(), u1.getTotalScore()));
        
        String[][] data = new String[allUsers.size()][3];
        for (int i = 0; i < allUsers.size(); i++) {
            User u = allUsers.get(i);
            data[i][0] = String.valueOf(i + 1);  // Rank
            data[i][1] = u.getUsername();         // Username
            data[i][2] = String.valueOf(u.getTotalScore()); // Total Score
        }
        
        return data;
    }

    private void logout() {
        dispose();
        new LoginFrame();
    }
}



