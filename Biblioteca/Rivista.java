import java.time.LocalDate;

public class Rivista extends Pubblicazione {
    private String periodicita;

    public Rivista( String titolo, LocalDate dataPubblicazione, int numeroPagine, String periodicita) {
        super( titolo, dataPubblicazione, numeroPagine);
        this.periodicita = periodicita;
    }

    public String getPeriodicita() {
        return periodicita; 
    }
    public void setPeriodicita(String periodicita) {
        this.periodicita = periodicita; 
    }
    @Override
    public LocalDate calcolaDataRestituzioneBase(LocalDate dataPrestito) {
        return dataPrestito.plusMonths(1);
    }
    @Override
    public String toString() {
        return super.toString() + " Periodicità='" + periodicita + "'\n";
    }
}
