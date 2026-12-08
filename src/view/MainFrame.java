package view;

import controller.LaboratoryController;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private LaboratoryController kontrolleri;
    private JPanel paneliKryesor;
    private CardLayout layoutKarta;

    public MainFrame() {
        kontrolleri = new LaboratoryController();
        inicializoNderfaqen();
    }

    private void inicializoNderfaqen() {
        setTitle("Sistemi i Menaxhimit të Laboratorëve");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Paneli i sipërm me gradient
        JPanel paneliSiperm = krijoPanelinSiperm();
        add(paneliSiperm, BorderLayout.NORTH);

        // Shiriti anësor
        JPanel shiritiAnesor = krijoShiritinAnesor();
        add(shiritiAnesor, BorderLayout.WEST);

        // Zona kryesore e përmbajtjes me CardLayout
        layoutKarta = new CardLayout();
        paneliKryesor = new JPanel(layoutKarta);
        paneliKryesor.setBackground(new Color(245, 247, 250));

        // Shton pamje të ndryshme
        paneliKryesor.add(new DashboardPanel(kontrolleri), "dashboard");
        paneliKryesor.add(new LaboratoryPanel(kontrolleri), "laboratoret");
        paneliKryesor.add(new ReservationPanel(kontrolleri), "rezervimet");
        paneliKryesor.add(new EquipmentPanel(kontrolleri), "pajisjet");

        add(paneliKryesor, BorderLayout.CENTER);

        layoutKarta.show(paneliKryesor, "dashboard");
    }

    private JPanel krijoPanelinSiperm() {
        JPanel paneli = new JPanel(new BorderLayout());
        paneli.setPreferredSize(new Dimension(0, 70));
        paneli.setBackground(new Color(41, 98, 255));

        JLabel etiketaTitullit = new JLabel("  Sistemi i Menaxhimit të Laboratorëve");
        etiketaTitullit.setFont(new Font("Segoe UI", Font.BOLD, 24));
        etiketaTitullit.setForeground(Color.WHITE);
        paneli.add(etiketaTitullit, BorderLayout.WEST);

        JLabel etiketaNentitullit = new JLabel("  ");
        etiketaNentitullit.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        etiketaNentitullit.setForeground(new Color(200, 220, 255));
        paneli.add(etiketaNentitullit, BorderLayout.EAST);

        return paneli;
    }

    private JPanel krijoShiritinAnesor() {
        JPanel shiritiAnesor = new JPanel();
        shiritiAnesor.setLayout(new BoxLayout(shiritiAnesor, BoxLayout.Y_AXIS));
        shiritiAnesor.setPreferredSize(new Dimension(220, 0));
        shiritiAnesor.setBackground(new Color(30, 41, 59));
        shiritiAnesor.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        shtoButonMenu(shiritiAnesor, "■ Dashboard", "dashboard");
        shtoButonMenu(shiritiAnesor, "▣ Laboratorët", "laboratoret");
        shtoButonMenu(shiritiAnesor, "◈ Rezervimet", "rezervimet");
        shtoButonMenu(shiritiAnesor, "◆ Pajisjet", "pajisjet");

        shiritiAnesor.add(Box.createVerticalGlue());

        // Copyright në fund të sidebar-it
        JLabel etiketaCopyright = new JLabel("  © 2025 SK Development");
        etiketaCopyright.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        etiketaCopyright.setForeground(new Color(148, 163, 184));
        etiketaCopyright.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        shiritiAnesor.add(etiketaCopyright);

        return shiritiAnesor;
    }

    private void shtoButonMenu(JPanel shiritiAnesor, String teksti, String emriKartes) {
        JButton butoni = new JButton(teksti);
        butoni.setMaximumSize(new Dimension(220, 50));
        butoni.setAlignmentX(Component.LEFT_ALIGNMENT);
        butoni.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        butoni.setForeground(Color.WHITE);
        butoni.setBackground(new Color(30, 41, 59));
        butoni.setBorderPainted(false);
        butoni.setFocusPainted(false);
        butoni.setHorizontalAlignment(SwingConstants.LEFT);
        butoni.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));

        butoni.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                butoni.setBackground(new Color(51, 65, 85));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                butoni.setBackground(new Color(30, 41, 59));
            }
        });

        butoni.addActionListener(e -> layoutKarta.show(paneliKryesor, emriKartes));

        shiritiAnesor.add(butoni);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MainFrame().setVisible(true);
        });
    }
}