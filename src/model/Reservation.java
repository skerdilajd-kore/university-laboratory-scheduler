package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {
//Klasa Reservation përfaqëson një rezervim për një laborator.
//Sherben per mbajtjen e gjithe informacionit se cili profesor e ka bërë rezervimin,për çfarë date dhe ore, dhe për cilën lëndë.

    private String id;
    private String idLaboratori;
    private String emriProfesori;
    private String lenda;
    private LocalDate data;
    private LocalTime oraFillimit;
    private LocalTime oraMbarimit;
    private int numriStudenteve;
    private String qellimi;
    private String statusi;

    public Reservation(String id, String idLaboratori, String emriProfesori, String lenda, LocalDate data, LocalTime oraFillimit, LocalTime oraMbarimit) {
        this.id = id;
        this.idLaboratori = idLaboratori;
        this.emriProfesori = emriProfesori;
        this.lenda = lenda;
        this.data = data;
        this.oraFillimit = oraFillimit;
        this.oraMbarimit = oraMbarimit;
        this.statusi = "Aktive";
    }

    // Getters dhe Setters
    public String getId() { 
        return id; 
    }
    
    public void setId(String id) { 
        this.id = id; 
    }
    
    public String getIdLaboratori() { 
        return idLaboratori; 
    }
    
    public void setIdLaboratori(String idLaboratori) { 
        this.idLaboratori = idLaboratori; 
    }
    
    public String getEmriProfesori() { 
        return emriProfesori; 
    }
    
    public void setEmriProfesori(String emriProfesori) { 
        this.emriProfesori = emriProfesori; 
    }
    
    public String getLenda() { 
        return lenda; 
    }
    
    public void setLenda(String lenda) { 
        this.lenda = lenda; 
    }
    
    public LocalDate getData() { 
        return data; 
    }
    
    public void setData(LocalDate data) { 
        this.data = data; 
    }
    
    public LocalTime getOraFillimit() { 
        return oraFillimit; 
    }
    
    public void setOraFillimit(LocalTime oraFillimit) { 
        this.oraFillimit = oraFillimit; 
    }
    
    public LocalTime getOraMbarimit() { 
        return oraMbarimit; 
    }
    
    public void setOraMbarimit(LocalTime oraMbarimit) { 
        this.oraMbarimit = oraMbarimit; 
    }
    
    public int getNumriStudenteve() { 
        return numriStudenteve; 
    }
    
    public void setNumriStudenteve(int numriStudenteve) { 
        this.numriStudenteve = numriStudenteve; 
    }
    
    public String getQellimi() { 
        return qellimi; 
    }
    
    public void setQellimi(String qellimi) { 
        this.qellimi = qellimi; 
    }
    
    public String getStatusi() { 
        return statusi; 
    }
    
    public void setStatusi(String statusi) { 
        this.statusi = statusi; 
    }
}