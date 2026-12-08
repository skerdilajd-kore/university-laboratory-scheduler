package view;

import controller.LaboratoryController;
import model.Equipment;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EquipmentPanel extends JPanel {
    private LaboratoryController kontrolleri;
    private JTable tabela;
    private DefaultTableModel modeliTabeles;

    public EquipmentPanel(LaboratoryController kontrolleri) {
        this.kontrolleri = kontrolleri;
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        inicializoNderfaqen();
        ngarkoTeDhenat();
    }

    private void inicializoNderfaqen() {
        JPanel paneliSiperm = new JPanel(new BorderLayout());
        paneliSiperm.setBackground(new Color(245, 247, 250));

        JLabel etiketaTitullit = new JLabel("Menaxhimi i Pajisjeve");
        etiketaTitullit.setFont(new Font("Segoe UI", Font.BOLD, 28));
        etiketaTitullit.setForeground(new Color(30, 41, 59));
        paneliSiperm.add(etiketaTitullit, BorderLayout.WEST);

        JButton butoniShto = krijoButonStilizuar("➕ Shto Pajisje", new Color(34, 197, 94));
        butoniShto.addActionListener(e -> shfaqDialogunShto());
        paneliSiperm.add(butoniShto, BorderLayout.EAST);

        add(paneliSiperm, BorderLayout.NORTH);

        String[] kolonat = {"ID", "Emri", "Kategoria", "Sasia", "Gjendja"};
        modeliTabeles = new DefaultTableModel(kolonat, 0) {
            @Override
            public boolean isCellEditable(int rreshti, int kolona) {
                return false;
            }
        };
        tabela = new JTable(modeliTabeles);
        tabela.setRowHeight(40);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabela.getTableHeader().setBackground(new Color(241, 245, 249));
        tabela.setSelectionBackground(new Color(219, 234, 254));

        JScrollPane rrjedhesiPane = new JScrollPane(tabela);
        rrjedhesiPane.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));
        add(rrjedhesiPane, BorderLayout.CENTER);

        JPanel paneliButonave = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        paneliButonave.setBackground(new Color(245, 247, 250));

        JButton butoniModifiko = krijoButonStilizuar("✏️ Modifiko", new Color(59, 130, 246));
        butoniModifiko.addActionListener(e -> shfaqDialogunModifiko());
        paneliButonave.add(butoniModifiko);

        JButton butoniFshi = krijoButonStilizuar("🗑️ Fshi", new Color(239, 68, 68));
        butoniFshi.addActionListener(e -> fshiPajisje());
        paneliButonave.add(butoniFshi);

        add(paneliButonave, BorderLayout.SOUTH);
    }

    private void ngarkoTeDhenat() {
        modeliTabeles.setRowCount(0);
        List<Equipment> pajisjet = kontrolleri.merrTeGjithaPajisjet();
        for (Equipment paj : pajisjet) {
            modeliTabeles.addRow(new Object[]{
                    paj.getId(),
                    paj.getEmri(),
                    paj.getKategoria(),
                    paj.getSasia(),
                    paj.getGjendja()
            });
        }
    }

    private void shfaqDialogunShto() {
        JDialog dialogu = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Shto Pajisje të Re", true);
        dialogu.setLayout(new BorderLayout(10, 10));
        dialogu.setSize(450, 380);
        dialogu.setLocationRelativeTo(this);

        JPanel paneliFormes = new JPanel(new GridLayout(5, 2, 10, 15));
        paneliFormes.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField fushaId = new JTextField("EQ" + System.currentTimeMillis());
        JTextField fushaEmri = new JTextField();
        JComboBox<String> zgjedhjaKategorise = new JComboBox<>(new String[]{"Kompjuterë", "Pajisje", "Mobilje", "Software", "Tjetër"});
        JTextField fushaSasia = new JTextField();
        JComboBox<String> zgjedhjaGjendjes = new JComboBox<>(new String[]{"Shumë i mirë", "I mirë", "I kënaqshëm", "Duhet riparim"});

        paneliFormes.add(new JLabel("ID:"));
        paneliFormes.add(fushaId);
        paneliFormes.add(new JLabel("Emri:"));
        paneliFormes.add(fushaEmri);
        paneliFormes.add(new JLabel("Kategoria:"));
        paneliFormes.add(zgjedhjaKategorise);
        paneliFormes.add(new JLabel("Sasia:"));
        paneliFormes.add(fushaSasia);
        paneliFormes.add(new JLabel("Gjendja:"));
        paneliFormes.add(zgjedhjaGjendjes);

        dialogu.add(paneliFormes, BorderLayout.CENTER);

        JPanel paneliButonave = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton butoniRuaj = krijoButonStilizuar("Ruaj", new Color(34, 197, 94));
        butoniRuaj.addActionListener(e -> {
            try {
                Equipment pajisja = new Equipment(
                        fushaId.getText(),
                        fushaEmri.getText(),
                        (String) zgjedhjaKategorise.getSelectedItem(),
                        Integer.parseInt(fushaSasia.getText()),
                        (String) zgjedhjaGjendjes.getSelectedItem()
                );
                kontrolleri.shtoPajisje(pajisja);
                ngarkoTeDhenat();
                dialogu.dispose();
                JOptionPane.showMessageDialog(this, "Pajisja u shtua me sukses!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gabim në të dhëna!", "Gabim", JOptionPane.ERROR_MESSAGE);
            }
        });
        paneliButonave.add(butoniRuaj);

        JButton butoniAnulo = krijoButonStilizuar("Anulo", new Color(100, 116, 139));
        butoniAnulo.addActionListener(e -> dialogu.dispose());
        paneliButonave.add(butoniAnulo);

        dialogu.add(paneliButonave, BorderLayout.SOUTH);
        dialogu.setVisible(true);
    }

    private void shfaqDialogunModifiko() {
        int rreshtiZgjedhur = tabela.getSelectedRow();
        if (rreshtiZgjedhur == -1) {
            JOptionPane.showMessageDialog(this, "Ju lutem zgjidhni një pajisje!");
            return;
        }

        String id = (String) modeliTabeles.getValueAt(rreshtiZgjedhur, 0);
        Equipment pajisja = kontrolleri.merrTeGjithaPajisjet().stream()
                .filter(paj -> paj.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (pajisja == null) return;

        JDialog dialogu = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Modifiko Pajisjen", true);
        dialogu.setLayout(new BorderLayout(10, 10));
        dialogu.setSize(450, 380);
        dialogu.setLocationRelativeTo(this);

        JPanel paneliFormes = new JPanel(new GridLayout(5, 2, 10, 15));
        paneliFormes.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField fushaEmri = new JTextField(pajisja.getEmri());
        JComboBox<String> zgjedhjaKategorise = new JComboBox<>(new String[]{"Kompjuterë", "Pajisje", "Mobilje", "Software", "Tjetër"});
        zgjedhjaKategorise.setSelectedItem(pajisja.getKategoria());
        JTextField fushaSasia = new JTextField(String.valueOf(pajisja.getSasia()));
        JComboBox<String> zgjedhjaGjendjes = new JComboBox<>(new String[]{"Shumë i mirë", "I mirë", "I kënaqshëm", "Duhet riparim"});
        zgjedhjaGjendjes.setSelectedItem(pajisja.getGjendja());

        paneliFormes.add(new JLabel("Emri:"));
        paneliFormes.add(fushaEmri);
        paneliFormes.add(new JLabel("Kategoria:"));
        paneliFormes.add(zgjedhjaKategorise);
        paneliFormes.add(new JLabel("Sasia:"));
        paneliFormes.add(fushaSasia);
        paneliFormes.add(new JLabel("Gjendja:"));
        paneliFormes.add(zgjedhjaGjendjes);

        dialogu.add(paneliFormes, BorderLayout.CENTER);

        JPanel paneliButonave = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton butoniRuaj = krijoButonStilizuar("Ruaj", new Color(34, 197, 94));
        butoniRuaj.addActionListener(e -> {
            try {
                pajisja.setEmri(fushaEmri.getText());
                pajisja.setKategoria((String) zgjedhjaKategorise.getSelectedItem());
                pajisja.setSasia(Integer.parseInt(fushaSasia.getText()));
                pajisja.setGjendja((String) zgjedhjaGjendjes.getSelectedItem());
                kontrolleri.perditesoPajisje(pajisja);
                ngarkoTeDhenat();
                dialogu.dispose();
                JOptionPane.showMessageDialog(this, "Pajisja u përditësua me sukses!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gabim në të dhëna!", "Gabim", JOptionPane.ERROR_MESSAGE);
            }
        });
        paneliButonave.add(butoniRuaj);

        JButton butoniAnulo = krijoButonStilizuar("Anulo", new Color(100, 116, 139));
        butoniAnulo.addActionListener(e -> dialogu.dispose());
        paneliButonave.add(butoniAnulo);

        dialogu.add(paneliButonave, BorderLayout.SOUTH);
        dialogu.setVisible(true);
    }

    private void fshiPajisje() {
        int rreshtiZgjedhur = tabela.getSelectedRow();
        if (rreshtiZgjedhur == -1) {
            JOptionPane.showMessageDialog(this, "Ju lutem zgjidhni një pajisje!");
            return;
        }

        int konfirmo = JOptionPane.showConfirmDialog(this, 
                "A jeni të sigurt që dëshironi ta fshini këtë pajisje?", 
                "Konfirmo", 
                JOptionPane.YES_NO_OPTION);

        if (konfirmo == JOptionPane.YES_OPTION) {
            String id = (String) modeliTabeles.getValueAt(rreshtiZgjedhur, 0);
            kontrolleri.fshiPajisje(id);
            ngarkoTeDhenat();
            JOptionPane.showMessageDialog(this, "Pajisja u fshi me sukses!");
        }
    }

    private JButton krijoButonStilizuar(String teksti, Color ngjyraSfondi) {
        JButton butoni = new JButton(teksti);
        butoni.setFont(new Font("Segoe UI", Font.BOLD, 13));
        butoni.setForeground(Color.WHITE);
        butoni.setBackground(ngjyraSfondi);
        butoni.setBorderPainted(false);
        butoni.setFocusPainted(false);
        butoni.setPreferredSize(new Dimension(150, 40));
        butoni.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return butoni;
    }
}