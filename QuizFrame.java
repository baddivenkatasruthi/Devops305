import javax.swing.*;
import java.awt.*;
import java.util.List;

public class QuizFrame extends JFrame {

    private String username;
    private String concept;
    private List<Question> questions;
    private QuizManager manager;
    private DashboardFrame dashboard;
    private int index = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JLabel timerLabel;
    private JLabel progressLabel;
    private JRadioButton opt1, opt2, opt3, opt4;
    private ButtonGroup group;
    private JButton nextBtn;
    private JButton skipBtn;
    
    private Timer countdownTimer;
    private int timeRemaining;
    private static final int TIME_PER_QUESTION = 10;
    private boolean answered = false;

    public QuizFrame(String username, String concept, List<Question> questions, QuizManager manager, DashboardFrame dashboard) {
        this.username = username;
        this.concept = concept;
        this.questions = questions;
        this.manager = manager;
        this.dashboard = dashboard;
        this.index = 0;
        this.score = 0;

        setTitle("Java Quiz - " + concept);
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initUI();
        setVisible(true);
        
        startTimer();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header with progress and timer
        JPanel headerPanel = new JPanel(new BorderLayout());
        progressLabel = new JLabel("Question " + (index + 1) + " of " + Math.min(10, questions.size()));
        progressLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        headerPanel.add(progressLabel, BorderLayout.WEST);

        timerLabel = new JLabel("Time: " + TIME_PER_QUESTION + "s");
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        timerLabel.setForeground(Color.RED);
        headerPanel.add(timerLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Question panel
        JPanel questionPanel = new JPanel(new BorderLayout());
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        questionPanel.add(questionLabel, BorderLayout.NORTH);

        // Options panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        group = new ButtonGroup();
        group.add(opt1);
        group.add(opt2);
        group.add(opt3);
        group.add(opt4);

        opt1.setFont(new Font("SansSerif", Font.PLAIN, 13));
        opt2.setFont(new Font("SansSerif", Font.PLAIN, 13));
        opt3.setFont(new Font("SansSerif", Font.PLAIN, 13));
        opt4.setFont(new Font("SansSerif", Font.PLAIN, 13));

        opt1.addActionListener(e -> answered = true);
        opt2.addActionListener(e -> answered = true);
        opt3.addActionListener(e -> answered = true);
        opt4.addActionListener(e -> answered = true);

        optionsPanel.add(opt1);
        optionsPanel.add(opt2);
        optionsPanel.add(opt3);
        optionsPanel.add(opt4);

        questionPanel.add(optionsPanel, BorderLayout.CENTER);
        mainPanel.add(questionPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        skipBtn = new JButton("Skip");
        skipBtn.addActionListener(e -> nextQuestion());
        nextBtn = new JButton("Next");
        nextBtn.addActionListener(e -> nextQuestion());
        
        buttonPanel.add(skipBtn);
        buttonPanel.add(nextBtn);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        loadQuestion();
    }

    private void loadQuestion() {
        answered = false;
        group.clearSelection();
        
        if (index >= Math.min(10, questions.size())) {
            showResults();
            return;
        }

        Question q = questions.get(index);
        questionLabel.setText((index + 1) + ". " + q.getText());
        List<String> opts = q.getOptions();
        opt1.setText(opts.get(0));
        opt2.setText(opts.get(1));
        opt3.setText(opts.get(2));
        opt4.setText(opts.get(3));

        progressLabel.setText("Question " + (index + 1) + " of " + Math.min(10, questions.size()));
        
        timeRemaining = TIME_PER_QUESTION;
        updateTimerDisplay();
        startTimer();
    }

    private void startTimer() {
        if (countdownTimer != null) {
            countdownTimer.stop();
        }

        countdownTimer = new Timer(1000, e -> {
            timeRemaining--;
            updateTimerDisplay();

            if (timeRemaining <= 0) {
                countdownTimer.stop();
                checkAnswer();
                nextQuestion();
            }
        });
        countdownTimer.start();
    }

    private void updateTimerDisplay() {
        timerLabel.setText("Time: " + Math.max(0, timeRemaining) + "s");
        if (timeRemaining <= 3) {
            timerLabel.setForeground(Color.RED);
        } else {
            timerLabel.setForeground(Color.BLUE);
        }
    }

    private void nextQuestion() {
        if (countdownTimer != null) {
            countdownTimer.stop();
        }

        if (answered) {
            checkAnswer();
        }

        index++;
        loadQuestion();
    }

    private void checkAnswer() {
        int selected = -1;
        if (opt1.isSelected()) selected = 0;
        if (opt2.isSelected()) selected = 1;
        if (opt3.isSelected()) selected = 2;
        if (opt4.isSelected()) selected = 3;

        if (selected == questions.get(index).getCorrectIndex()) {
            score++;
        }
    }

    private void showResults() {
        if (countdownTimer != null) {
            countdownTimer.stop();
        }

        Result result = new Result(username, concept, score, Math.min(10, questions.size()));
        manager.saveResult(result);

        JOptionPane.showMessageDialog(this,
                "Quiz Complete!\n\nScore: " + score + "/" + Math.min(10, questions.size()) +
                "\nAccuracy: " + String.format("%.2f%%", result.getAccuracy()),
                "Quiz Result",
                JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }
}

