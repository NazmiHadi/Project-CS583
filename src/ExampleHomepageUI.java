
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ExampleHomepageUI extends JFrame implements ActionListener
{
    private JLabel lblTitle, lblWelcome;
    private JButton btnProfile, btnSettings, btnLogout, btnTicket;

    private UI ui;

    public ExampleHomepageUI(UI ui)
    {
        this.ui = ui;
        
        setTitle("Homepage");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblTitle = new JLabel("HOMEPAGE", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        panel.add(lblTitle, gbc);

        lblWelcome = new JLabel("Welcome to the system!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridy = 1;

        panel.add(lblWelcome, gbc);

        btnProfile = new JButton("Profile");

        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridx = 0;

        panel.add(btnProfile, gbc);

        btnSettings = new JButton("Settings");

        gbc.gridx = 1;

        panel.add(btnSettings, gbc);
        
        btnTicket = new JButton("Ticket");
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridx = 3;
        panel.add(btnTicket, gbc);        

        btnLogout = new JButton("Logout");

        gbc.gridy = 3;
        gbc.gridx = 1;
        gbc.gridwidth = 2;

        panel.add(btnLogout, gbc);

        btnProfile.addActionListener(this);
        btnSettings.addActionListener(this);
        btnLogout.addActionListener(this);
        btnTicket.addActionListener(this);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == btnProfile) {
            JOptionPane.showMessageDialog(this, "Profile clicked!");
        }

        if (e.getSource() == btnSettings) {
            JOptionPane.showMessageDialog(this, "Settings clicked!");
        }

        if (e.getSource() == btnLogout) {
            ui.showLogin();
            this.dispose();
        }
        
        if (e.getSource() == btnTicket) {
            ui.showTicket();
        }
    }
}
