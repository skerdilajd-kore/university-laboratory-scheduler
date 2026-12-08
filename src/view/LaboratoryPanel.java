package view;

import controller.LaboratoryController;
import model.Laboratory;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LaboratoryPanel extends JPanel {
    private LaboratoryController kontrolleri;
    private JTable tabela;
    private DefaultTableModel modeliTabeles;

    public LaboratoryPanel(LaboratoryController kontrolleri) {
        this.kontrolleri = kontrolleri;
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        inicializoNderfaqen();
        ngarkoTeDhenat();
        
        // Rifreskon të dhënat çdo herë që paneli bëhet i dukshëm
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent evt) {
                ngarkoTeDhenat();
            }
        });
    }

    private void inicializoNderfaqen() {
        // Paneli i sipërm
        JPanel paneliSiperm = new JPanel(new BorderLayout());
        paneliSiperm.setBackground(new Color(245, 247, 250));

        JLabel etiketaTitullit = new JLabel("Menaxhimi i Laboratorëve");
        etiketaTitullit.setFont(new Font("Segoe UI", Font.BOLD, 28));
        etiketaTitullit.setForeground(new Color(30, 41, 59));
        paneliSiperm.add(etiketaTitullit, BorderLayout.WEST);

        JButton butoniShto = krijoButonStilizuar("➕ Shto Laborator", new Color(34, 197, 94));
        butoniShto.addActionListener(e -> shfaqDialogunShto());
        paneliSiperm.add(butoniShto, BorderLayout.EAST);

        add(paneliSiperm, BorderLayout.NORTH);

        // Tabela
        String[] kolonat = {"ID", "Emri", "Kapaciteti", "Ndërtesa", "Kati", "Statusi"};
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

        // Paneli i butonave
        JPanel paneliButonave = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        paneliButonave.setBackground(new Color(245, 247, 250));

        JButton butoniModifiko = krijoButonStilizuar("✏️ Modifiko", new Color(59, 130, 246));
        butoniModifiko.addActionListener(e -> shfaqDialogunModifiko());
        paneliButonave.add(butoniModifiko);

        JButton butoniFshi = krijoButonStilizuar("🗑️ Fshi", new Color(239, 68, 68));
        butoniFshi.addActionListener(e -> fshiLaborator());
        paneliButonave.add(butoniFshi);

        add(paneliButonave, BorderLayout.SOUTH);
    }

    private void ngarkoTeDhenat() {
        modeliTabeles.setRowCount(0);
        List<Laboratory> laboratoret = kontrolleri.merrTeGjitheLaboratoret();
        for (Laboratory lab : laboratoret) {
            // Numeron rezervimet aktive për këtë laborator
            long numriRezervimeve = kontrolleri.merrRezervimetSipasLaboratori(lab.getId()).size();
            String statusi = lab.eshteDishponueshem() ? 
                "✅ Disponueshëm" : 
                "❌ I zënë (" + numriRezervimeve + " rezervime)";
            
            modeliTabeles.addRow(new Object[]{
                    lab.getId(),
                    lab.getEmri(),
                    lab.getKapaciteti(),
                    lab.getNdertesa(),
                    lab.getKati(),
                    statusi
            });
        }
    }

    private void shfaqDialogunShto() {
        JDialog dialogu = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Shto Laborator", true);
        dialogu.setLayout(new BorderLayout(10, 10));
        dialogu.setSize(450, 400);
        dialogu.setLocationRelativeTo(this);

        JPanel paneliFormes = new JPanel(new GridLayout(5, 2, 10, 15));
        paneliFormes.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField fushaId = new JTextField();
        JTextField fushaEmri = new JTextField();
        JTextField fushaKapaciteti = new JTextField();
        JTextField fushaNdertesa = new JTextField();
        JTextField fushaKati = new JTextField();

        paneliFormes.add(new JLabel("ID:"));
        paneliFormes.add(fushaId);
        paneliFormes.add(new JLabel("Emri:"));
        paneliFormes.add(fushaEmri);
        paneliFormes.add(new JLabel("Kapaciteti:"));
        paneliFormes.add(fushaKapaciteti);
        paneliFormes.add(new JLabel("Ndërtesa:"));
        paneliFormes.add(fushaNdertesa);
        paneliFormes.add(new JLabel("Kati:"));
        paneliFormes.add(fushaKati);

        dialogu.add(paneliFormes, BorderLayout.CENTER);

        JPanel paneliButonave = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton butoniRuaj = krijoButonStilizuar("Ruaj", new Color(34, 197, 94));
        butoniRuaj.addActionListener(e -> {
            try {
                Laboratory lab = new Laboratory(
                        fushaId.getText(),
                        fushaEmri.getText(),
                        Integer.parseInt(fushaKapaciteti.getText()),
                        fushaNdertesa.getText(),
                        fushaKati.getText()
                );
                kontrolleri.shtoLaborator(lab);
                ngarkoTeDhenat();
                dialogu.dispose();
                JOptionPane.showMessageDialog(this, "Laboratori u shtua me sukses!");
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
             JOptionPane.showMessageDialog(this, "Ju lutem zgjidhni një laborator!");
             return;
         }

         String id = (String) modeliTabeles.getValueAt(rreshtiZgjedhur, 0);
         Laboratory lab = kontrolleri.merrLaboratorSipasId(id);

         JDialog dialogu = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Modifiko Laboratorin", true);
         dialogu.setLayout(new BorderLayout(10, 10));
         dialogu.setSize(450, 400);
         dialogu.setLocationRelativeTo(this);

         JPanel paneliFormes = new JPanel(new GridLayout(5, 2, 10, 15));
         paneliFormes.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

         JTextField fushaEmri = new JTextField(lab.getEmri());
         JTextField fushaKapaciteti = new JTextField(String.valueOf(lab.getKapaciteti()));
         JTextField fushaNdertesa = new JTextField(lab.getNdertesa());
         JTextField fushaKati = new JTextField(lab.getKati());
         JCheckBox kontrolliDishponueshem = new JCheckBox("Disponueshëm", lab.eshteDishponueshem());

         paneliFormes.add(new JLabel("Emri:"));
         paneliFormes.add(fushaEmri);
         paneliFormes.add(new JLabel("Kapaciteti:"));
         paneliFormes.add(fushaKapaciteti);
         paneliFormes.add(new JLabel("Ndërtesa:"));
         paneliFormes.add(fushaNdertesa);
         paneliFormes.add(new JLabel("Kati:"));
         paneliFormes.add(fushaKati);
         paneliFormes.add(new JLabel("Statusi:"));
         paneliFormes.add(kontrolliDishponueshem);

         dialogu.add(paneliFormes, BorderLayout.CENTER);

         JPanel paneliButonave = new JPanel(new FlowLayout(FlowLayout.RIGHT));
         JButton butoniRuaj = krijoButonStilizuar("Ruaj", new Color(34, 197, 94));
         butoniRuaj.addActionListener(e -> {
             try {
                 lab.setEmri(fushaEmri.getText());
                 lab.setKapaciteti(Integer.parseInt(fushaKapaciteti.getText()));
                 lab.setNdertesa(fushaNdertesa.getText());
                 lab.setKati(fushaKati.getText());
                 lab.setDishponueshem(kontrolliDishponueshem.isSelected());
                 kontrolleri.perditesoLaborator(lab);
                 ngarkoTeDhenat();
                 dialogu.dispose();
                 JOptionPane.showMessageDialog(this, "Laboratori u përditësua me sukses!");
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

     private void fshiLaborator() {
         int rreshtiZgjedhur = tabela.getSelectedRow();
         if (rreshtiZgjedhur == -1) {
             JOptionPane.showMessageDialog(this, "Ju lutem zgjidhni një laborator!");
             return;
         }

         int konfirmo = JOptionPane.showConfirmDialog(this, 
                 "A jeni të sigurt që dëshironi ta fshini këtë laborator?", 
                 "Konfirmo", 
                 JOptionPane.YES_NO_OPTION);

         if (konfirmo == JOptionPane.YES_OPTION) {
             String id = (String) modeliTabeles.getValueAt(rreshtiZgjedhur, 0);
             kontrolleri.fshiLaborator(id);
             ngarkoTeDhenat();
             JOptionPane.showMessageDialog(this, "Laboratori u fshi me sukses!");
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