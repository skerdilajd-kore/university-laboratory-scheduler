package model;

public class Equipment {
    // Klasa Equipment përfaqëson pajisjet që ndodhen në laboratorë.
	// Sherben per te ruajtur informacionin për emrin, kategorinë, sasinë dhe gjendjen e pajisjes.
	
	private String id;
    private String emri;
    private String kategoria;
    private int sasia;
    private String gjendja;
    private String idLaboratori;

    public Equipment(String id, String emri, String kategoria, int sasia, String gjendja) {
        this.id = id;
        this.emri = emri;
        this.kategoria = kategoria;
        this.sasia = sasia;
        this.gjendja = gjendja;
    }

 // Getters dhe Setters,hërbejnë për të bërë të mundur marrjen e vlerave (get) dhe ndryshimin e vlerave të variablave të fushës (set).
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
    
    public String getKategoria() { 
        return kategoria; 
    }
    
    public void setKategoria(String kategoria) { 
        this.kategoria = kategoria; 
    }
    
    public int getSasia() { 
        return sasia; 
    }
    
    public void setSasia(int sasia) { 
        this.sasia = sasia; 
    }
    
    public String getGjendja() { 
        return gjendja; 
    }
    
    public void setGjendja(String gjendja) { 
        this.gjendja = gjendja; 
    }
    
    public String getIdLaboratori() { 
        return idLaboratori; 
    }
    
    public void setIdLaboratori(String idLaboratori) { 
        this.idLaboratori = idLaboratori; 
    }
}