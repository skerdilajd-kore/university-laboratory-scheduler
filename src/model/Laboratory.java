package model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Laboratory {
    private String id;
    private String emri;
    private int kapaciteti;
    private String ndertesa;
    private String kati;
    private List<String> pajisjet;
    private boolean eshteDishponueshem;
    private LocalTime oraHapjes;
    private LocalTime oraMbylljes;

    public Laboratory(String id, String emri, int kapaciteti, String ndertesa, String kati) {
        this.id = id;
        this.emri = emri;
        this.kapaciteti = kapaciteti;
        this.ndertesa = ndertesa;
        this.kati = kati;
        this.pajisjet = new ArrayList<>();
        this.eshteDishponueshem = true;
        this.oraHapjes = LocalTime.of(8, 0);
        this.oraMbylljes = LocalTime.of(20, 0);
    }

    // Getters dhe Setters
    public String getId() { 
        return id; 
    }
    
    public void setId(String id) { 
        this.id = id; 
    }
    
    public String getEmri() { 
        return emri; 
    }
    
    public void setEmri(String emri) { 
        this.emri = emri; 
    }
    
    public int getKapaciteti() { 
        return kapaciteti; 
    }
    
    public void setKapaciteti(int kapaciteti) { 
        this.kapaciteti = kapaciteti; 
    }
    
    public String getNdertesa() { 
        return ndertesa; 
    }
    
    public void setNdertesa(String ndertesa) { 
        this.ndertesa = ndertesa; 
    }
    
    public String getKati() { 
        return kati; 
    }
    
    public void setKati(String kati) { 
        this.kati = kati; 
    }
    
    public List<String> getPajisjet() { 
        return pajisjet; 
    }
    
    public void shtoPajisje(String artikull) { 
        this.pajisjet.add(artikull); 
    }
    
    public void fshiPajisje(String artikull) { 
        this.pajisjet.remove(artikull); 
    }
    
    public boolean eshteDishponueshem() { 
        return eshteDishponueshem; 
    }
    
    public void setDishponueshem(boolean dishponueshem) { 
        eshteDishponueshem = dishponueshem; 
    }
    
    public LocalTime getOraHapjes() { 
        return oraHapjes; 
    }
    
    public void setOraHapjes(LocalTime oraHapjes) { 
        this.oraHapjes = oraHapjes; 
    }
    
    public LocalTime getOraMbylljes() { 
        return oraMbylljes; 
    }
    
    public void setOraMbylljes(LocalTime oraMbylljes) { 
        this.oraMbylljes = oraMbylljes; 
    }
}