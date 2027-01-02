import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class InvoicePage extends JFrame
{
  private static final String[] LABELS = {"Invoice ID:", "Ticket day:", "Ticket date:", "Time:",
          "Grand Prix:", "Jenis tiket:", "Kuantiti:", "Harga seunit:", "Jumlah:", "Rating:"};

  // Panggil bila user beli tiket: auto generate, simpan, papar
  public static void buy(UI ui, String race, String ticketType, int quantity, double price)
  {
      LocalDateTime now = LocalDateTime.now();
      String[] days = {"Isnin","Selasa","Rabu","Khamis","Jumaat","Sabtu","Ahad"};

      String[] data = {
          "INV-" + now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmssSSS")),
          days[now.getDayOfWeek().getValue() - 1],
          now.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
          now.format(DateTimeFormatter.ofPattern("hh:mm a")),
          race,
          ticketType,
          String.valueOf(quantity),
          String.format("$%.2f", price),
          String.format("$%.2f", price * quantity),
          "-"
      };

      save(data);
      new InvoicePage(ui, data);
  }

  public InvoicePage(UI ui, String[] data)
  {
      setTitle("F1 Grand Prix - Invoice");
      setSize(520, 560);
      setLocationRelativeTo(null);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLayout(new BorderLayout(10,10));
      add(createMenu(ui, "INVOICE"), BorderLayout.NORTH);

      JPanel details = new JPanel(new GridLayout(0,2,10,10));
      details.setBorder(BorderFactory.createEmptyBorder(10,40,30,40));
      JLabel ratingValue = new JLabel(data[9]);
      for (int i = 0; i < LABELS.length; i++) {
          details.add(new JLabel(LABELS[i]));
          details.add(i == 9 ? ratingValue : new JLabel(data[i]));
      }
      add(details, BorderLayout.CENTER);

      // Pilihan bintang di bawah invoice
      JPanel ratingPanel = new JPanel(new GridLayout(2,1));
      ratingPanel.setBorder(BorderFactory.createEmptyBorder(0,20,15,20));
      ratingPanel.add(new JLabel("Give us your rating", SwingConstants.CENTER));

      JPanel starPanel = new JPanel();
      JButton[] stars = new JButton[5];
      for (int i = 0; i < 5; i++) {
          int value = i + 1;
          stars[i] = new JButton("\u2606");
          stars[i].setFont(new Font("Dialog", Font.PLAIN, 22));
          stars[i].addActionListener(e -> {
              data[9] = value + " / 5";
              ratingValue.setText(data[9]);
              showStars(stars, value);
              update(data);
          });
          starPanel.add(stars[i]);
      }
      if (!data[9].equals("-")) showStars(stars, data[9].charAt(0) - '0');
      ratingPanel.add(starPanel);
      add(ratingPanel, BorderLayout.SOUTH);
      setVisible(true);
  }

  private void showStars(JButton[] stars, int value)
  {
      for (int i = 0; i < stars.length; i++) {
          stars[i].setText(i < value ? "\u2605" : "\u2606");
      }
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

  // ===== SENARAI INVOICE =====
  public static void showList(UI ui)
  {
      ArrayList<String[]> invoices = loadAll();
      InvoicePage page = new InvoicePage();
      page.setTitle("F1 Grand Prix - List of Invoices");
      page.setSize(520, 420);
      page.setLocationRelativeTo(null);
      page.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      page.add(page.createMenu(ui, "LIST OF INVOICES"), BorderLayout.NORTH);

      DefaultListModel<String> model = new DefaultListModel<>();
      for (String[] d : invoices) {
          model.addElement(d[0] + "  |  " + d[2] + "  |  " + d[4] + "  |  " + d[8]);
      }
      JList<String> list = new JList<>(model);
      list.addListSelectionListener(e -> {
          int i = list.getSelectedIndex();
          if (!e.getValueIsAdjusting() && i >= 0) {
              page.dispose();
              new InvoicePage(ui, invoices.get(i));
          }
      });
      page.add(new JScrollPane(list), BorderLayout.CENTER);
      page.setVisible(true);
  }

  private InvoicePage() { } // untuk window senarai

  // ===== SIMPAN & BACA FAIL =====
  private static final String FILE = "invoices.txt";

  private static void save(String[] data)
  {
      try (PrintWriter out = new PrintWriter(new FileWriter(FILE, true))) {
          out.println(String.join(";", data));
      } catch (IOException e) {
          System.out.println("Gagal simpan invoice: " + e.getMessage());
      }
  }

  // Simpan semula bila rating berubah (cari ikut invoice ID)
  private static void update(String[] data)
  {
      ArrayList<String[]> list = loadAll();
      try (PrintWriter out = new PrintWriter(new FileWriter(FILE))) {
          for (String[] row : list) {
              out.println(String.join(";", row[0].equals(data[0]) ? data : row));
          }
      } catch (IOException e) {
          System.out.println("Gagal simpan rating: " + e.getMessage());
      }
  }

  private static ArrayList<String[]> loadAll()
  {
      ArrayList<String[]> list = new ArrayList<>();
      try (BufferedReader in = new BufferedReader(new FileReader(FILE))) {
          String line;
          while ((line = in.readLine()) != null) {
              String[] data = line.split(";");
              if (data.length == 10) list.add(data);
          }
      } catch (IOException e) {
          // fail belum wujud = belum ada invoice
      }
      return list;
  }

  private static String[] latest()
  {
      ArrayList<String[]> list = loadAll();
      return list.isEmpty() ? null : list.get(list.size() - 1);
  }
}
