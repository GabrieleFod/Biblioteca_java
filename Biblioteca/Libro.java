import java.time.LocalDate;

public class Libro extends Pubblicazione {
    private String isbn;
    private String autore;

    public Libro( String titolo, LocalDate dataPubblicazione, int numeroPagine, String isbn, String autore) {
        super( titolo, dataPubblicazione, numeroPagine);
        this.isbn = isbn;
        this.autore = autore;
    }

    public String getIsbn() {
        return isbn; 
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn; 
    }

    public String getAutore() {
        return autore; 
    }
    public void setAutore(String autore) {
        this.autore = autore; 
    }
    @Override
    public LocalDate calcolaDataRestituzioneBase(LocalDate dataPrestito) {
        return dataPrestito.plusMonths(2);
    }
    @Override
    public String toString() {
        return super.toString() + ", ISBN='" + isbn + "'\n Autore='" + autore + "'\n";
    }
    
}
