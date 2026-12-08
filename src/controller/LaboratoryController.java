package controller;

import model.Laboratory;
import model.Reservation;
import model.Equipment;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LaboratoryController {
    private List<Laboratory> laboratoret;
    private List<Reservation> rezervimet;
    private List<Equipment> listaPajisjeve;
    
    

    public LaboratoryController() {
        laboratoret = new ArrayList<>();
        rezervimet = new ArrayList<>();
        listaPajisjeve = new ArrayList<>();
        inicializoDhenaShembull();
    }

    private void inicializoDhenaShembull() {
    	
        // Laboratorë shembull
        Laboratory lab1 = new Laboratory("LAB001", "Laboratori i Informatikës 1", 30, "Ndërtesa A", "Kati 2");
        lab1.shtoPajisje("Kompjuter Dell");
        lab1.shtoPajisje("Projektor");
        laboratoret.add(lab1);

        Laboratory lab2 = new Laboratory("LAB002", "Laboratori i Statistikës", 25, "Ndërtesa B", "Kati 1");
        lab2.shtoPajisje("Kompjuter HP");
        lab2.shtoPajisje("Smart Board");
        laboratoret.add(lab2);

        Laboratory lab3 = new Laboratory("LAB003", "Laboratori i Ekonometrisë", 20, "Ndërtesa A", "Kati 3");
        lab3.shtoPajisje("Workstation");
        laboratoret.add(lab3);

        // Pajisje shembull
        listaPajisjeve.add(new Equipment("EQ001", "Kompjuter Dell Optiplex", "Kompjuterë", 30, "I mirë"));
        listaPajisjeve.add(new Equipment("EQ002", "Projektor Epson", "Pajisje", 3, "I mirë"));
        listaPajisjeve.add(new Equipment("EQ003", "Smart Board", "Pajisje", 2, "Shumë i mirë"));
    }

    // Metodat e laboratorëve
    public void shtoLaborator(Laboratory lab) {
        laboratoret.add(lab);
       
    }

    public void perditesoLaborator(Laboratory lab) {
        for (int i = 0; i < laboratoret.size(); i++) {
            if (laboratoret.get(i).getId().equals(lab.getId())) {
                laboratoret.set(i, lab);
                break;
            }
        }
    }

    public void fshiLaborator(String id) {
        laboratoret.removeIf(lab -> lab.getId().equals(id));
    }

    public Laboratory merrLaboratorSipasId(String id) {
        return laboratoret.stream()
                .filter(lab -> lab.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Laboratory> merrTeGjitheLaboratoret() {
        return new ArrayList<>(laboratoret);
    }

    public List<Laboratory> kerkoLaboratore(String pyetja) {
        return laboratoret.stream()
                .filter(lab -> lab.getEmri().toLowerCase().contains(pyetja.toLowerCase()) ||
                              lab.getNdertesa().toLowerCase().contains(pyetja.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Laboratory> merrLaboratoretEDishponueshem() {
        return laboratoret.stream()
                .filter(Laboratory::eshteDishponueshem)
                .collect(Collectors.toList());
    }

    // Metodat e rezervimeve
    
    // Kontrollon nëse ka konflikt kohor me rezervime ekzistuese
    public boolean kaKonfliktKohor(String idLaboratori, LocalDate data, LocalTime oraFillimit, LocalTime oraMbarimit, String idRezervimi) {
        return rezervimet.stream()
                .filter(rez -> rez.getIdLaboratori().equals(idLaboratori))
                .filter(rez -> rez.getData().equals(data))
                .filter(rez -> idRezervimi == null || !rez.getId().equals(idRezervimi)) // Përjashtoje rezervimin aktual kur përditëson
                .anyMatch(rez -> {
                    LocalTime fillimi = rez.getOraFillimit();
                    LocalTime mbarimi = rez.getOraMbarimit();
                    
                    // Kontrollon nëse ka përplasje kohore
                    return (oraFillimit.isBefore(mbarimi) && oraMbarimit.isAfter(fillimi));
                });
    }
    
    public void shtoRezervim(Reservation rezervim) {
        // Kontrollon për konflikt kohor para se të shtosh
        if (kaKonfliktKohor(rezervim.getIdLaboratori(), rezervim.getData(), 
                           rezervim.getOraFillimit(), rezervim.getOraMbarimit(), null)) {
            throw new IllegalArgumentException("Ky laborator është i zënë në këtë interval kohor!");
        }
        
        // Kontrollon kapacitetin e laboratorit
        Laboratory lab = merrLaboratorSipasId(rezervim.getIdLaboratori());
        if (lab != null && rezervim.getNumriStudenteve() > lab.getKapaciteti()) {
            throw new IllegalArgumentException("Numri i studentëve (" + rezervim.getNumriStudenteve() + 
                    ") tejkalon kapacitetin e laboratorit (" + lab.getKapaciteti() + ")!");
        }
        
        rezervimet.add(rezervim);
        
        // Shënon laboratorin si të zënë kur krijohet rezervim
        if (lab != null) {
            lab.setDishponueshem(false);
        }
    }

    public void perditesoRezervim(Reservation rezervim) {
        // Kontrollon për konflikt kohor para se të përditësohet
        if (kaKonfliktKohor(rezervim.getIdLaboratori(), rezervim.getData(), 
                           rezervim.getOraFillimit(), rezervim.getOraMbarimit(), rezervim.getId())) {
            throw new IllegalArgumentException("Ky laborator është i zënë në këtë interval kohor!");
        }
        
        // Kontrollon kapacitetin e laboratorit
        Laboratory lab = merrLaboratorSipasId(rezervim.getIdLaboratori());
        if (lab != null && rezervim.getNumriStudenteve() > lab.getKapaciteti()) {
            throw new IllegalArgumentException("Numri i studentëve (" + rezervim.getNumriStudenteve() + 
                    ") tejkalon kapacitetin e laboratorit (" + lab.getKapaciteti() + ")!");
        }
        
        for (int i = 0; i < rezervimet.size(); i++) {
            if (rezervimet.get(i).getId().equals(rezervim.getId())) {
                Reservation rezervimiVjeter = rezervimet.get(i);
                String idLabVjeter = rezervimiVjeter.getIdLaboratori();
                String idLabRi = rezervim.getIdLaboratori();
                
                rezervimet.set(i, rezervim);
                
                // Nëse laboratori është ndryshuar
                if (!idLabVjeter.equals(idLabRi)) {
                    // Liron laboratorin e vjetër nëse nuk ka rezervime të tjera
                    boolean kaRezervimeVjeter = rezervimet.stream()
                            .anyMatch(rez -> rez.getIdLaboratori().equals(idLabVjeter) && !rez.getId().equals(rezervim.getId()));
                    if (!kaRezervimeVjeter) {
                        Laboratory labVjeter = merrLaboratorSipasId(idLabVjeter);
                        if (labVjeter != null) {
                            labVjeter.setDishponueshem(true);
                        }
                    }
                    
                    // Zë laboratorin e ri
                    Laboratory labRi = merrLaboratorSipasId(idLabRi);
                    if (labRi != null) {
                        labRi.setDishponueshem(false);
                    }
                }
                break;
            }
        }
    }

    public void fshiRezervim(String id) {
        // Gjen rezervimin para se ta fshihet për të marrë ID e laboratorit
        Reservation rezervimi = rezervimet.stream()
                .filter(rez -> rez.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (rezervimi != null) {
            // Fshi rezervimin
            rezervimet.removeIf(rez -> rez.getId().equals(id));
            
            // Kontrollon nëse ka rezervime të tjera për këtë laborator
            boolean kaRezervimeTjera = rezervimet.stream()
                    .anyMatch(rez -> rez.getIdLaboratori().equals(rezervimi.getIdLaboratori()));
            
            // Nëse nuk ka rezervime të tjera, shënon laboratorin si të disponueshëm
            if (!kaRezervimeTjera) {
                Laboratory lab = merrLaboratorSipasId(rezervimi.getIdLaboratori());
                if (lab != null) {
                    lab.setDishponueshem(true);
                }
            }
        }
    }

    public List<Reservation> merrTeGjithaRezervimet() {
        return new ArrayList<>(rezervimet);
    }

    public List<Reservation> merrRezervimetSipasLaboratori(String idLaboratori) {
        return rezervimet.stream()
                .filter(rez -> rez.getIdLaboratori().equals(idLaboratori))
                .collect(Collectors.toList());
    }

    // Metodat e pajisjeve
    public void shtoPajisje(Equipment pajisje) {
        listaPajisjeve.add(pajisje);
       
    }

    public void perditesoPajisje(Equipment pajisje) {
        for (int i = 0; i < listaPajisjeve.size(); i++) {
            if (listaPajisjeve.get(i).getId().equals(pajisje.getId())) {
                listaPajisjeve.set(i, pajisje);
                break;
            }
        }
    }

    public void fshiPajisje(String id) {
        listaPajisjeve.removeIf(paj -> paj.getId().equals(id));
    }

    public List<Equipment> merrTeGjithaPajisjet() {
        return new ArrayList<>(listaPajisjeve);
    }
}