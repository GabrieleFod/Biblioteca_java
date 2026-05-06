import java.time.LocalDate;

public class Pubblicazione {
    protected static int contatore = 0;
    protected int numeroProgressivo;
    protected String titolo;
    protected LocalDate dataPubblicazione;
    protected int numeroPagine;
    protected boolean disponibile;
    protected LocalDate dataRestituzione;
    
    
    public Pubblicazione(String titolo, LocalDate dataPubblicazione, int numeroPagine) {
        this.numeroProgressivo = contatore++;
        this.titolo = titolo;
        this.dataPubblicazione = dataPubblicazione;
        this.numeroPagine = numeroPagine;
        this.disponibile = true;
    }
    
    public int getNumeroProgressivo() { 
        return numeroProgressivo; 
    }
    
    public String getTitolo() { 
        return titolo; 
    }
    
    public LocalDate getDataPubblicazione() { 
        return dataPubblicazione; 
    }
    
    public int getNumeroPagine() { 
        return numeroPagine; 
    }
    
    public boolean isDisponibile() { 
        return disponibile; 
    }
    
    public LocalDate getDataRestituzione() { 
        return dataRestituzione; 
    }
    
   

    public void setDisponibile(boolean disponibile) {
        this.disponibile = disponibile;
    }

    public void setDataRestituzione(LocalDate dataRestituzione) {
        this.dataRestituzione = dataRestituzione;
    }

    
    public LocalDate calcolaDataRestituzioneBase(LocalDate dataPrestito) {
        
        return dataPrestito;
    }
    
    
    public boolean presta(String recapito, LocalDate dataPrestito) {
        if (disponibile) {
            this.disponibile = false;
            
            
            this.dataRestituzione = calcolaDataRestituzioneBase(dataPrestito);
            return true;
        }
        return false;
    }
    @Override
    public String toString() {
        return "Pubblicazione{" +
                "\nnumeroProgressivo=" + numeroProgressivo +
                "\n titolo='" + titolo + '\'' +
                "\n dataPubblicazione=" + dataPubblicazione +
                "\n numeroPagine=" + numeroPagine +
                "\n disponibile=" + disponibile +
                "\n dataRestituzione=" + dataRestituzione +
                 "\n"+'\'' +
                '}';
    }

}

