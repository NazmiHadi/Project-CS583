import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HelpPage extends JFrame
{
  private static final String SUPPORT_EMAIL = "support@example.com"; // tukar email sebenar
  private static final String FILE = "complaints.txt";

  private final JTextField txtEmail = new JTextField();
  private final JTextArea txtAduan = new JTextArea(8, 30);
  private final JLabel lblHelpId = new JLabel();

  public HelpPage(UI ui)
  {
      setTitle("F1 Grand Prix - Help");
      setSize(520, 480);
      setLocationRelativeTo(null);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLayout(new BorderLayout(10,10));
      add(createMenu(ui, "HELP"), BorderLayout.NORTH);

      JPanel info = new JPanel(new GridLayout(0,1,5,5));
      info.add(new JLabel("Email bantuan: " + SUPPORT_EMAIL));
      info.add(lblHelpId);
      info.add(new JLabel("Email anda:"));
      info.add(txtEmail);
      info.add(new JLabel("Aduan:"));

      txtAduan.setLineWrap(true);
      txtAduan.setWrapStyleWord(true);

      JPanel form = new JPanel(new BorderLayout(5,5));
      form.setBorder(BorderFactory.createEmptyBorder(0,30,0,30));
      form.add(info, BorderLayout.NORTH);
      form.add(new JScrollPane(txtAduan), BorderLayout.CENTER);
      add(form, BorderLayout.CENTER);

      JButton btnSubmit = new JButton("Hantar Aduan");
      btnSubmit.addActionListener(e -> submit());
      JPanel bottom = new JPanel();
      bottom.add(btnSubmit);
      add(bottom, BorderLayout.SOUTH);

      newHelpId();
      setVisible(true);
  }

  // Auto generate Help ID ikut tarikh dan masa
  private void newHelpId()
  {
      String id = "HLP-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmssSSS"));
      lblHelpId.setText("Help ID: " + id);
  }

  private void submit()
  {
      String email = txtEmail.getText().trim();
      String aduan = txtAduan.getText().trim();

      if (!email.contains("@") || aduan.isEmpty()) {
          JOptionPane.showMessageDialog(this, "Sila isi email yang sah dan aduan.");
          return;
      }

      try (PrintWriter out = new PrintWriter(new FileWriter(FILE, true))) {
          out.println(lblHelpId.getText() + ";" + email + ";" + aduan.replace('\n', ' '));
      } catch (IOException e) {
          JOptionPane.showMessageDialog(this, "Gagal simpan aduan.");
          return;
      }

      JOptionPane.showMessageDialog(this, "Aduan disimpan. " + lblHelpId.getText());
      txtEmail.setText("");
      txtAduan.setText("");
      newHelpId();
  }

  // ===== MULA: MENU (tampal dalam setiap page) =====
  private JPanel createMenu(UI ui, String pageTitle)
  {
      JPopupMenu menu = new JPopupMenu();
      addMenu(menu, "Homepage", () -> ui.showHomepage());
      addMenu(menu, "Ticket Menu", () -> ui.showTicketMenu());
      addMenu(menu, "Invoice", () -> {
          String[] last = InvoicePage.latest();
          if (last == null) InvoicePage.showList(ui);
          else new InvoicePage(ui, last);
      });
      addMenu(menu, "List of Invoices", () -> InvoicePage.showList(ui));
      addMenu(menu, "Profile", () -> ui.showProfile());
      addMenu(menu, "Help", () -> ui.showHelp());
      menu.addSeparator();
      addMenu(menu, "Log Out", () -> ui.showLogin());

      JButton btnMenu = new JButton("\u2630");
      btnMenu.addActionListener(e -> menu.show(btnMenu, 0, btnMenu.getHeight()));

      JPanel header = new JPanel(new BorderLayout(10,0));
      header.add(btnMenu, BorderLayout.WEST);
      header.add(new JLabel(pageTitle), BorderLayout.CENTER);
      return header;
  }

  private void addMenu(JPopupMenu menu, String name, Runnable open)
  {
      JMenuItem item = new JMenuItem(name);
      item.addActionListener(e -> {
          dispose();
          open.run();
      });
      menu.add(item);
  }
  // ===== TAMAT: MENU =====
}
