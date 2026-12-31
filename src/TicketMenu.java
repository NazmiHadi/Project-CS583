import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicketMenu extends JFrame{

    private JButton btnPlus, btnMinus;

    private JLabel qtyLabel;

    int ticketQty = 1;

    public TicketMenu(){

        setTitle("F1 Ticket Menu");
        setSize(400, 600);
        setLocation(750, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout(10, 10));

        //title
        JLabel titleLabel = new JLabel("TICKET MENU", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.RED);
        contentPane.add(titleLabel, BorderLayout.NORTH);

        //Gambar
        ImageIcon icon = new ImageIcon("track.png");
        Image scaled = icon.getImage().getScaledInstance(350, 200, Image.SCALE_SMOOTH);
        JLabel trackLabel = new JLabel(new ImageIcon(scaled));
        contentPane.add(trackLabel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        JPanel typePanel = new JPanel(new FlowLayout());
        String[] ticketTypes = {"General Admissions", "Hillstand", "Grandstand", "VIP Suite", "Paddock Club"};
        JComboBox ticketBox = new JComboBox(ticketTypes);
        typePanel.add(new JLabel("Type of ticket:"));
        typePanel.add(ticketBox);

        bottomPanel.add(typePanel);

        ticketBox.setSelectedIndex(1);

        JPanel pricePanel = new JPanel(new GridLayout(1, 2));
        pricePanel.setBorder(BorderFactory.createLineBorder(Color.BLUE));

        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.add(new JLabel("Hillstand", SwingConstants.CENTER));
        infoPanel.add(new JLabel("$200", SwingConstants.CENTER));

        JPanel quantityPanel = new JPanel(new FlowLayout());
        quantityPanel.add(btnMinus = new JButton("-"));
        quantityPanel.add(qtyLabel = new JLabel(String.valueOf(ticketQty)));
        quantityPanel.add(btnPlus = new JButton("+"));

        pricePanel.add(infoPanel);
        pricePanel.add(quantityPanel);
        bottomPanel.add(pricePanel);

        JButton getButton = new JButton("Check Out");
        bottomPanel.add(getButton);

        contentPane.add(bottomPanel, BorderLayout.SOUTH);

    }

    public void actionPerformed(ActionEvent e){
        if (e.getSource() == btnMinus){
            
        }
    }
}

