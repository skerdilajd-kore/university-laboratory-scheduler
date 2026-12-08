package view;

import controller.LaboratoryController;
import model.Reservation;
import model.Laboratory;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ReservationPanel extends JPanel {
    private LaboratoryController kontrolleri;
    private JTable tabela;
    private DefaultTableModel modeliTabeles;

    public ReservationPanel(LaboratoryController kontrolleri) {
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

        JLabel etiketaTitullit = new JLabel("Rezervimet e Laboratorëve");
        etiketaTitullit.setFont(new Font("Segoe UI", Font.BOLD, 28));
        etiketaTitullit.setForeground(new Color(30, 41, 59));
        paneliSiperm.add(etiketaTitullit, BorderLayout.WEST);

        JButton butoniShto = krijoButonStilizuar("➕ Krijo Rezervim", new Color(34, 197, 94));
        butoniShto.addActionListener(e -> shfaqDialogunShto());
        paneliSiperm.add(butoniShto, BorderLayout.EAST);

        add(paneliSiperm, BorderLayout.NORTH);

        String[] kolonat = {"ID", "Laboratori", "Profesori", "Lënda", "Data", "Orari", "Statusi"};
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

        JButton butoniFshi = krijoButonStilizuar("🗑️ Anulo Rezervimin", new Color(239, 68, 68));
        butoniFshi.addActionListener(e -> fshiRezervim());
        paneliButonave.add(butoniFshi);

        add(paneliButonave, BorderLayout.SOUTH);
    }

    private void ngarkoTeDhenat() {
        modeliTabeles.setRowCount(0);
        List<Reservation> rezervimet = kontrolleri.merrTeGjithaRezervimet();
        for (Reservation rez : rezervimet) {
            Laboratory lab = kontrolleri.merrLaboratorSipasId(rez.getIdLaboratori());
            String emriLaboratori = lab != null ? lab.getEmri() : "N/A";
            
            modeliTabeles.addRow(new Object[]{
                    rez.getId(),
                    emriLaboratori,
                    rez.getEmriProfesori(),
                    rez.getLenda(),
                    rez.getData().toString(),
                    rez.getOraFillimit() + " - " + rez.getOraMbarimit(),
                    rez.getStatusi()
            });
        }
    }

    private void shfaqDialogunShto() {
        JDialog dialogu = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Krijo Rezervim të Ri", true);
        dialogu.setLayout(new BorderLayout(10, 10));
        dialogu.setSize(500, 500);
        dialogu.setLocationRelativeTo(this);

        JPanel paneliFormes = new JPanel(new GridLayout(8, 2, 10, 15));
        paneliFormes.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField fushaId = new JTextField("RES" + System.currentTimeMillis());
        
        JComboBox<String> zgjedhjaLaboratori = new JComboBox<>();
        for (Laboratory lab : kontrolleri.merrTeGjitheLaboratoret()) {
            zgjedhjaLaboratori.addItem(lab.getId() + " - " + lab.getEmri());
        }
        
        JTextField fushaProfesor = new JTextField();
        JTextField fushaLenda = new JTextField();
        JTextField fushaData = new JTextField(LocalDate.now().toString());
        JTextField fushaOraFillimit = new JTextField("09:00");
        JTextField fushaOraMbarimit = new JTextField("11:00");
        JTextField fushaStudentet = new JTextField();

        paneliFormes.add(new JLabel("ID Rezervimi:"));
        paneliFormes.add(fushaId);
        paneliFormes.add(new JLabel("Laboratori:"));
        paneliFormes.add(zgjedhjaLaboratori);
        paneliFormes.add(new JLabel("Profesori:"));
        paneliFormes.add(fushaProfesor);
        paneliFormes.add(new JLabel("Lënda:"));
        paneliFormes.add(fushaLenda);
        paneliFormes.add(new JLabel("Data (YYYY-MM-DD):"));
        paneliFormes.add(fushaData);
        paneliFormes.add(new JLabel("Ora Fillimit (HH:MM):"));
        paneliFormes.add(fushaOraFillimit);
        paneliFormes.add(new JLabel("Ora Mbarimit (HH:MM):"));
        paneliFormes.add(fushaOraMbarimit);
        paneliFormes.add(new JLabel("Nr. Studentëve:"));
        paneliFormes.add(fushaStudentet);

        dialogu.add(paneliFormes, BorderLayout.CENTER);

        JPanel paneliButonave = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton butoniRuaj = krijoButonStilizuar("Ruaj", new Color(34, 197, 94));
        butoniRuaj.addActionListener(e -> {
            try {
                String idLaboratori = ((String) zgjedhjaLaboratori.getSelectedItem()).split(" - ")[0];
                Reservation rezervimi = new Reservation(
                        fushaId.getText(),
                        idLaboratori,
                        fushaProfesor.getText(),
                        fushaLenda.getText(),
                        LocalDate.parse(fushaData.getText()),
                        LocalTime.parse(fushaOraFillimit.getText()),
                        LocalTime.parse(fushaOraMbarimit.getText())
                );
                rezervimi.setNumriStudenteve(Integer.parseInt(fushaStudentet.getText()));
                
                // Ne rast shtimi rezervimi
                kontrolleri.shtoRezervim(rezervimi);
                ngarkoTeDhenat();
                dialogu.dispose();
                JOptionPane.showMessageDialog(this, "Rezervimi u krijua me sukses!");
            } catch (IllegalArgumentException ex) {
                // Kap gabimin e konfliktit kohor
                JOptionPane.showMessageDialog(this, 
                    ex.getMessage(), 
                    "Konflikt Kohor", 
                    JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Gabim në të dhëna: " + ex.getMessage(), 
                    "Gabim", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        paneliButonave.add(butoniRuaj);

        JButton butoniAnulo = krijoButonStilizuar("Anulo", new Color(100, 116, 139));
        butoniAnulo.addActionListener(e -> dialogu.dispose());
        paneliButonave.add(butoniAnulo);

        dialogu.add(paneliButonave, BorderLayout.SOUTH);
        dialogu.setVisible(true);
    }

    private void fshiRezervim() {
        int rreshtiZgjedhur = tabela.getSelectedRow();
        if (rreshtiZgjedhur == -1) {
            JOptionPane.showMessageDialog(this, "Ju lutem zgjidhni një rezervim!");
            return;
        }

        int konfirmo = JOptionPane.showConfirmDialog(this, 
                "A jeni të sigurt që dëshironi ta anuloni këtë rezervim?", 
                "Konfirmo", 
                JOptionPane.YES_NO_OPTION);

        if (konfirmo == JOptionPane.YES_OPTION) {
            String id = (String) modeliTabeles.getValueAt(rreshtiZgjedhur, 0);
            kontrolleri.fshiRezervim(id);
            ngarkoTeDhenat();
            JOptionPane.showMessageDialog(this, "Rezervimi u anulua me sukses!");
        }
    }

    private JButton krijoButonStilizuar(String teksti, Color ngjyraSfondi) {
        JButton butoni = new JButton(teksti);
        butoni.setFont(new Font("Segoe UI", Font.BOLD, 13));
        butoni.setForeground(Color.WHITE);
        butoni.setBackground(ngjyraSfondi);
        butoni.setBorderPainted(false);
        butoni.setFocusPainted(false);
        butoni.setPreferredSize(new Dimension(180, 40));
        butoni.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return butoni;
    }
}