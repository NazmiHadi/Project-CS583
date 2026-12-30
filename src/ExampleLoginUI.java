import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.awt.*;

public class ExampleLoginUI extends JFrame implements ActionListener{

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    
    private UI ui;
    String userFilePath;

    public ExampleLoginUI(UI ui, String userFilePath) {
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
        registerButton = new JButton("Register");

        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(loginButton, gbc);

        gbc.gridx = 1;
        panel.add(registerButton, gbc);

        loginButton.addActionListener(this);
        registerButton.addActionListener(this);

        add(panel);
        setVisible(true);
    }
    
    private UserList getUsers() {
        UserFileManager userFile = new UserFileManager(userFilePath);
        return userFile.getUsers();
    }
    
    private boolean userExist(String username, String password) {
        UserList users = getUsers();
        
        for(int i = 0; i < users.length(); i++) {
            if (username.equals(users.get(i).getName()) && password.equals(users.get(i).getPassword())) {
                return true;
            } 
        } 
        return false;
    }
    
    private boolean usernameExist(String username) {
        UserList users = getUsers();
        
        for(int i = 0; i < users.length(); i++) {
            if (username.equals(users.get(i).getName())) {
                return true;
            } 
        } 
        return false;
    }
    
    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        if(userExist(username, password)) {
            ui.showHomepage();
            return;
        } else {
            JOptionPane.showMessageDialog(null, "Invalid username or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }    
    }
    
    private void register() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter username and password", "Registration Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        UserFileManager userFile = new UserFileManager(userFilePath);
        
        if (usernameExist(username)) {
            JOptionPane.showMessageDialog(null, "Username Already Exist!", "Registration Failed", JOptionPane.ERROR_MESSAGE);
        } else {
            userFile.addUser(userFilePath, username, password);
            JOptionPane.showMessageDialog(null, "Registration Successful!");
            
            usernameField.setText("");
            passwordField.setText("");
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
    
        if (e.getSource() == loginButton) {
            login();
        } else if (e.getSource() == registerButton) {
            register();
        }
    }
    
    
}
