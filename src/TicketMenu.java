import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicketMenu extends JFrame implements ActionListener{

    private Ticket[] tickets = {
        new Ticket("General Admission", 100),
        new Ticket("Hillstand", 200),
        new Ticket("Grandstand", 350),
        new Ticket("VIP Suite", 1000),
        new Ticket("Paddock Club", 3000)};
        
    private CustomerOrder order = new CustomerOrder(tickets[1]);
    
    private JButton btnPlus, btnMinus, btnPurchase;

    private JLabel qtyLabel, nameLabel, priceLabel, trackLabel, limitLabel, infoLabel;
    
    private JPanel bottomPanel;
    
    private JComboBox ticketBox;

    public TicketMenu(){

        setTitle("F1 Ticket Menu");
        setSize(1080, 720);
        setLocation(750, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.BLACK);

        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout(10, 10));

        //title
        JLabel titleLabel = new JLabel("TICKET MENU", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.RED);
        contentPane.add(titleLabel, BorderLayout.NORTH);

        //Gambar
        trackLabel = new JLabel();
        trackLabel.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(trackLabel, BorderLayout.CENTER);

        bottomPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        bottomPanel.setBackground(Color.BLACK);
        
        infoLabel = new JLabel("", SwingConstants.CENTER);
        bottomPanel.add(infoLabel);

        JPanel typePanel = new JPanel(new FlowLayout());
        //String[] ticketTypes = {"General Admissions", "Hillstand", "Grandstand", "VIP Suite", "Paddock Club"};
        //JComboBox ticketBox = new JComboBox(ticketTypes);
        ticketBox = new JComboBox();
        for (Ticket t : tickets) {
            ticketBox.addItem(t.getTicketName());
        }
        
        typePanel.add(new JLabel("Type of ticket:"));
        typePanel.add(ticketBox);
        bottomPanel.add(typePanel);

        ticketBox.setSelectedIndex(1);

        JPanel pricePanel = new JPanel(new GridLayout(1, 2));
        pricePanel.setBorder(BorderFactory.createLineBorder(Color.BLUE));

        JPanel infoPanel = new JPanel(new GridLayout(1, 1));
        priceLabel = new JLabel("", SwingConstants.CENTER);
        infoPanel.add(priceLabel);

        JPanel quantityPanel = new JPanel(new FlowLayout());
        quantityPanel.add(btnMinus = new JButton("-"));
        quantityPanel.add(qtyLabel = new JLabel());
        quantityPanel.add(btnPlus = new JButton("+"));
        
        limitLabel = new JLabel("", SwingConstants.LEFT);

        pricePanel.add(infoPanel);
        pricePanel.add(quantityPanel);
        bottomPanel.add(pricePanel);

        btnPurchase = new JButton("Check Out");
        bottomPanel.add(btnPurchase);

        contentPane.add(bottomPanel, BorderLayout.SOUTH);
        
        btnPurchase.addActionListener(this);
        ticketBox.addActionListener(this);
        btnMinus.addActionListener(this);
        btnPlus.addActionListener(this);
        
        updateScreen();
        

    }

    public void actionPerformed(ActionEvent e){
        if (e.getSource() == ticketBox){
            order.setTicket(tickets[ticketBox.getSelectedIndex()]);
            order.setTicketQty(1);
        }
        
        if (e.getSource() == btnMinus){
            if(order.getTicketQty() > 1){
                order.decTicket();
            }
        }
        
        if (e.getSource() == btnPlus){
            if(order.getTicketQty() < 10)
                order.incTicket();
        }
        
        if(e.getSource() == btnPurchase){
            
        }
        
        updateScreen();
    }
    
    
    
    private void updateScreen(){
        priceLabel.setText("$" + order.getTicket().getTicketPrice());
        qtyLabel.setText("" + order.getTicketQty());
        
        double total = order.getTicket().getTicketPrice() * order.getTicketQty();
        btnPurchase.setText("$" + total + " - Check Out");
        
        ImageIcon icon = new ImageIcon("../ticket" + ticketBox.getSelectedIndex() + ".png");
        Image scaled = icon.getImage().getScaledInstance(700, 400, Image.SCALE_SMOOTH);
        trackLabel.setIcon(new ImageIcon(scaled));
        
        String info[] = {
            "Open areas, no reserved seat",
            "Grassy hill overlooking the track",
            "Reserved seat in a stand",
            "Private viewing area with food and drinks",
            "Premium hospitality above the pits"
        };
        
        infoLabel.setText(info[ticketBox.getSelectedIndex()]);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        infoLabel.setForeground(Color.WHITE);  
        
        if (order.getTicketQty() >= 10) {
            limitLabel.setText("*You can only purchase a maximum of 10 tickets");
            limitLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            limitLabel.setForeground(Color.RED);
            bottomPanel.add(limitLabel, 2);
        } else {
            bottomPanel.remove(limitLabel);
        }
        bottomPanel.revalidate();
        bottomPanel.repaint();
    }
}

