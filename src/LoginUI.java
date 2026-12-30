import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame implements ActionListener{

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton clearButton;
    
    private UI ui;
    String userFilePath;

    public LoginUI(UI ui, String userFilePath) {
        this.ui = ui;
        this.userFilePath = userFilePath;
        
        // Frame settings
        setTitle("Login Page");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("LOGIN", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // Username
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Username:"), gbc);

        usernameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(usernameField, gbc);

        // Password
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        // Buttons
        loginButton = new JButton("Login");
        clearButton = new JButton("Clear");

        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(loginButton, gbc);

        gbc.gridx = 1;
        panel.add(clearButton, gbc);

        loginButton.addActionListener(this);
        clearButton.addActionListener(this);

        add(panel);
        setVisible(true);
    }

    // Login validation
    private void login() {
        UserFileManager userFile = new UserFileManager(userFilePath);
        UserList users = userFile.getUsers();
        
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        boolean notLoggedIn = true;
        
        for(int i = 0; i < users.length(); i++) {
            if (username.equals(users.get(i).getName()) && password.equals(users.get(i).getPassword())) {
                ui.showHomepage();
                return;
            } 
        }
        JOptionPane.showMessageDialog(null, "Invalid username or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
    
        if (e.getSource() == loginButton) {
            login();
        }
    
        if (e.getSource() == clearButton) {
            usernameField.setText("");
            passwordField.setText("");
        }
    }
    
}
