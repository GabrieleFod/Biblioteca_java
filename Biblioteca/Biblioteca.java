
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Pubblicazione> pubblicazioni;
    
    public Biblioteca() {
        this.pubblicazioni = new ArrayList<Pubblicazione>();
    }
    
    public void aggiungiPubblicazione(Pubblicazione p) {
        pubblicazioni.add(p);
    }
    
    public boolean rimuoviPubblicazione(int numeroProgressivo) {
        for (int i = 0; i < pubblicazioni.size(); i++) {
            if (pubblicazioni.get(i).getNumeroProgressivo() == numeroProgressivo) {
                pubblicazioni.remove(i);
                return true;
            }
        }
        return false;
    }
    
    public Pubblicazione cercaPubblicazione(int numeroProgressivo) {
        for (int i = 0; i < pubblicazioni.size(); i++) {
            Pubblicazione p = pubblicazioni.get(i);
            if (p.getNumeroProgressivo() == numeroProgressivo) {
                return p;
            }
        }
        return null;
    }
    
    public void concediPrestito(int numeroProgressivo, String recapito)  {
        Pubblicazione p = cercaPubblicazione(numeroProgressivo);
        
        if (p == null) {;
            return;
        }
        
    }
    
    public void registraRestituzione(int numeroProgressivo) {
        Pubblicazione p = cercaPubblicazione(numeroProgressivo);
        
        if (p == null) {

            return;
        }
        
        
    }
}