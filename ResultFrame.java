import javax.swing.*;

public class ResultFrame extends JFrame {

    public ResultFrame(int score, int total) {
        setTitle("Quiz Result");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        double accuracy = (score * 100.0) / total;

        JLabel result = new JLabel(
            "<html>Score: " + score + "/" + total +
            "<br>Accuracy: " + accuracy + "%</html>",
            SwingConstants.CENTER
        );

        add(result);
        setVisible(true);
    }
}

