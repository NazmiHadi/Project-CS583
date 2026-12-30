
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ExampleHomepageUI extends JFrame implements ActionListener
{
    private JLabel lblTitle, lblWelcome;
    private JButton btnProfile, btnSettings, btnLogout;

    private UI ui;

    public ExampleHomepageUI(UI ui)
    {
        this.ui = ui;

        // Frame settings
        setTitle("Homepage");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        lblTitle = new JLabel("HOMEPAGE", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        panel.add(lblTitle, gbc);

        // Welcome message
        lblWelcome = new JLabel("Welcome to the system!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridy = 1;

        panel.add(lblWelcome, gbc);

        // Profile button
        btnProfile = new JButton("Profile");

        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridx = 0;

        panel.add(btnProfile, gbc);

        // Settings button
        btnSettings = new JButton("Settings");

        gbc.gridx = 1;

        panel.add(btnSettings, gbc);

        // Logout button
        btnLogout = new JButton("Logout");

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        panel.add(btnLogout, gbc);

        // Button listeners
        btnProfile.addActionListener(this);
        btnSettings.addActionListener(this);
        btnLogout.addActionListener(this);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == btnProfile)
        {
            JOptionPane.showMessageDialog(this, "Profile clicked!");
        }

        if (e.getSource() == btnSettings)
        {
            JOptionPane.showMessageDialog(this, "Settings clicked!");
        }

        if (e.getSource() == btnLogout)
        {
            ui.showLogin();
            this.dispose();
        }
    }
}
