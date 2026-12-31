
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame implements ActionListener
{
  private JTextField txtUsername;
  private JPasswordField txtPassword;
  private JButton btnLogin, btnClear,btnRegister;
  
  private UI ui;
  String userFilePath;
  
  public LoginPage(UI ui, String userFilePath)
  {
      this.ui = ui;
      this.userFilePath = userFilePath;
      
      setTitle("F1 Grand Prix - Login");
      setSize(520, 420);
      setLocationRelativeTo(null);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLayout(new BorderLayout(10,10));
      
      //Upper Banner
      JPanel topPanel = new JPanel(new BorderLayout());
      topPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 5, 30));
      
      /*JLabel lblImage = new JLabel("F1_Login.jpeg");
      lblImage.setPreferredSize(new Dimension(400, 140));
      lblImage.setBorder(BorderFactory.createLineBorder(new Color(255,6,0),2));
      lblImage.setFont(new Font("Arial", Font.BOLD, 16));
      topPanel.add(lblImage, BorderLayout.CENTER);*/
<<<<<<< HEAD
      ImageIcon rawIcon=new ImageIcon("C:/Users/user/Desktop/OOP Project Sem 3/Project-CS583/F1_Login.jpeg");
      JLabel lblImage = new JLabel() 
      {
        @Override
        protected void paintComponent(Graphics g) 
        {
            super.paintComponent(g);
            g.drawImage(rawIcon.getImage(), 0, 0, getWidth(), getHeight(), this);
        }
    };
        lblImage.setPreferredSize(new Dimension(400,140));
=======
      ImageIcon rawIcon=new ImageIcon("..//F1_Login.jpeg");
      JLabel lblImage;
      Image scaleImg=rawIcon.getImage().getScaledInstance(400,140, Image.SCALE_SMOOTH);
      
      lblImage=new JLabel(new ImageIcon(scaleImg), SwingConstants.CENTER);
      lblImage.setFont(new Font("Arial",Font.BOLD,19));
      lblImage.setPreferredSize(new Dimension(400,140));
>>>>>>> d004709059016436d22727e19f3617b874ee0e3c
      lblImage.setBorder(BorderFactory.createLineBorder(new Color(255,6,0),2));
      topPanel.add(lblImage, BorderLayout.CENTER);
      
      add(topPanel, BorderLayout.NORTH);
      
      //Name & Password
      JPanel formPanel = new JPanel(new GridLayout(2,2,10,15));
      formPanel.setBorder(BorderFactory.createEmptyBorder(20,50,20,50));
      
      formPanel.add(new JLabel("Username: "));
      txtUsername = new JTextField();
      formPanel.add(txtUsername);
      
      formPanel.add(new JLabel("Password: "));
      txtPassword = new JPasswordField();
      formPanel.add(txtPassword);
      
      add(formPanel, BorderLayout.CENTER);
      
      //Login & Clear Button
      JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,15,15));
      btnLogin = new JButton("Login");
      btnLogin.setBackground(new Color(225,6,0));
      btnLogin.setForeground(Color.WHITE);
      btnLogin.setPreferredSize(new Dimension(100,36));
      btnLogin.addActionListener(this);
      
      btnClear = new JButton("Clear");
      btnClear.setPreferredSize(new Dimension(100,36));
      btnClear.addActionListener(this);
      
      btnRegister = new JButton("Register");
      btnRegister.setBackground(new Color(225,6,0));
      btnRegister.setForeground(Color.WHITE);
      btnRegister.setPreferredSize(new Dimension(100,36));
      btnRegister.addActionListener(this);
      
      
      buttonPanel.add(btnLogin);
      buttonPanel.add(btnClear);
      buttonPanel.add(btnRegister);
      add(buttonPanel, BorderLayout.SOUTH);
      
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
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        
        if(userExist(username, password)) {
            ui.showHomepage();
            return;
        } else {
            JOptionPane.showMessageDialog(null, "Invalid username or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }    
    }
    
    private void register() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        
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
            
            txtUsername.setText("");
            txtPassword.setText("");
        }
    }
  @Override
  public void actionPerformed(ActionEvent e)
  {
      Object src = e.getSource();
      
      if(src==btnLogin)
      {
          login();
      }
      else if (src==btnClear)
      {
          txtUsername.setText("");
          txtPassword.setText("");
          txtUsername.requestFocus();
      }
      else if(src==btnRegister)
      {
          register();
      }
  }
  
}