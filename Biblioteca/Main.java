import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        
        Biblioteca biblioteca = new Biblioteca();
        
        
        Libro libro1 = new Libro("Il Signore degli Anelli", 
            LocalDate.of(1954, 7, 29), 1178, "978-8845292614", "J.R.R. Tolkien");
        
        Libro libro2 = new Libro("1984", 
            LocalDate.of(1949, 6, 8), 328, "978-8804668237", "George Orwell");
        
        
        Rivista rivista1 = new Rivista("National Geographic", 
            LocalDate.of(2023, 10, 1), 120, "true");
        

            biblioteca.aggiungiPubblicazione(libro1);
            biblioteca.aggiungiPubblicazione(libro2);
            biblioteca.aggiungiPubblicazione(rivista1);

        System.out.println("Libro 2:");
        System.out.println(libro2.toString());
        
        System.out.println("\nRivista 1:");
        System.out.println(rivista1.toString());
        

  
        System.out.println("Libro 1:");
        System.out.println(libro1.toString());
        
    
        biblioteca.rimuoviPubblicazione(libro2.getNumeroProgressivo());
        System.out.println("Rimozione del libro 2 (1984): " );
    
        
    }
}