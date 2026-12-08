package view;

import controller.LaboratoryController;
import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private LaboratoryController kontrolleri;
    private JLabel vleraLaboratoreTotal;
    private JLabel vleraLaboratoreDishponueshem;
    private JLabel vleraRezervimeAktive;
    private JLabel vleraPajisjeTotal;

    public DashboardPanel(LaboratoryController kontrolleri) {
        this.kontrolleri = kontrolleri;
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        inicializoNderfaqen();
        
        // Rifreskon të dhënat çdo herë që paneli bëhet i dukshëm
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent evt) {
                perditesoStatistikat();
            }
        });
    }

    private void inicializoNderfaqen() {
        JLabel etiketaTitullit = new JLabel("Dashboard");
        etiketaTitullit.setFont(new Font("Segoe UI", Font.BOLD, 28));
        etiketaTitullit.setForeground(new Color(30, 41, 59));
        add(etiketaTitullit, BorderLayout.NORTH);

        JPanel paneliStatistikave = new JPanel(new GridLayout(1, 4, 20, 0));
        paneliStatistikave.setBackground(new Color(245, 247, 250));

        // Krijon shiritat vertikal me referenca për të përditësuar vlerat
        paneliStatistikave.add(krijoKarteStatistike("Laboratorë Total", String.valueOf(kontrolleri.merrTeGjitheLaboratoret().size()), 
                new Color(59, 130, 246), 1));
        
        paneliStatistikave.add(krijoKarteStatistike("Laboratorë të Disponueshëm", String.valueOf(kontrolleri.merrLaboratoretEDishponueshem().size()), 
                new Color(34, 197, 94), 2));
        
        paneliStatistikave.add(krijoKarteStatistike("Rezervime Aktive", 
                String.valueOf(kontrolleri.merrTeGjithaRezervimet().size()), 
                new Color(249, 115, 22), 3));
        
        paneliStatistikave.add(krijoKarteStatistike("Pajisje Total", 
                String.valueOf(kontrolleri.merrTeGjithaPajisjet().size()), 
                new Color(168, 85, 247), 4));

        add(paneliStatistikave, BorderLayout.CENTER);
    }

    private JPanel krijoKarteStatistike(String titulli, String vlera, Color ngjyra, int tipi) {
        JPanel karta = new JPanel();
        karta.setLayout(new BorderLayout(10, 10));
        karta.setBackground(Color.WHITE);
        karta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        JLabel etiketaTitullit = new JLabel(titulli);
        etiketaTitullit.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        etiketaTitullit.setForeground(new Color(100, 116, 139));

        JLabel etiketaVleres = new JLabel(vlera);
        etiketaVleres.setFont(new Font("Segoe UI", Font.BOLD, 36));
        etiketaVleres.setForeground(ngjyra);

        // Ruan referencat për të përditësuar më vonë
        switch (tipi) {
            case 1:
                vleraLaboratoreTotal = etiketaVleres;
                break;
            case 2:
                vleraLaboratoreDishponueshem = etiketaVleres;
                break;
            case 3:
                vleraRezervimeAktive = etiketaVleres;
                break;
            case 4:
                vleraPajisjeTotal = etiketaVleres;
                break;
        }

        karta.add(etiketaTitullit, BorderLayout.NORTH);
        karta.add(etiketaVleres, BorderLayout.CENTER);

        return karta;
    }

    // Metoda për të përditësuar statistikat
    private void perditesoStatistikat() {
        if (vleraLaboratoreTotal != null) {
            vleraLaboratoreTotal.setText(String.valueOf(kontrolleri.merrTeGjitheLaboratoret().size()));
        }
        if (vleraLaboratoreDishponueshem != null) {
            vleraLaboratoreDishponueshem.setText(String.valueOf(kontrolleri.merrLaboratoretEDishponueshem().size()));
        }
        if (vleraRezervimeAktive != null) {
            vleraRezervimeAktive.setText(String.valueOf(kontrolleri.merrTeGjithaRezervimet().size()));
        }
        if (vleraPajisjeTotal != null) {
            vleraPajisjeTotal.setText(String.valueOf(kontrolleri.merrTeGjithaPajisjet().size()));
        }
    }
}