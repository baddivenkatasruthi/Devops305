import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private QuizManager manager;

    public LoginFrame(){
        super("Java Quiz - Login");
        manager = new QuizManager();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600,350);
        setLocationRelativeTo(null);
        initUI();
        setVisible(true);
    }

    private void initUI(){
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);

        JLabel title = new JLabel("Java Concept Quiz");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        c.gridwidth = 2; c.gridx=0; c.gridy=0; p.add(title,c);

        c.gridwidth=1; c.gridy=1; c.gridx=0; p.add(new JLabel("Username:"),c);
        userField = new JTextField(15); c.gridx=1; p.add(userField,c);

        c.gridy=2; c.gridx=0; p.add(new JLabel("Password:"),c);
        passField = new JPasswordField(15); c.gridx=1; p.add(passField,c);

        JButton login = new JButton("Login");
        JButton register = new JButton("Register");
        c.gridy=3; c.gridx=0; p.add(login,c); c.gridx=1; p.add(register,c);

        login.addActionListener(e -> doLogin());
        register.addActionListener(e -> doRegister());

        add(p);
    }

    private void doLogin(){
        String u = userField.getText().trim(); String p = new String(passField.getPassword());
        if(u.isEmpty() || p.isEmpty()){ JOptionPane.showMessageDialog(this, "Enter username and password"); return; }
        if(manager.validateLogin(u,p)){
            dispose(); new DashboardFrame(u, manager);
        } else JOptionPane.showMessageDialog(this, "Invalid credentials");
    }

    private void doRegister(){
        String u = userField.getText().trim(); String p = new String(passField.getPassword());
        if(u.isEmpty() || p.isEmpty()){ JOptionPane.showMessageDialog(this, "Enter username and password"); return; }
        if(manager.registerUser(u,p)) {
            JOptionPane.showMessageDialog(this, "Registration successful. You can login now.");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "This username is already registered.\nPlease login instead.",
                    "User Already Exists",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}


