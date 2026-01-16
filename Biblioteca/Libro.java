import java.time.LocalDate;

public class Libro extends Pubblicazione{
    private String isbn;

    public Libro(String titolo, LocalDate dataPubblicazione, int numPagine, String isbn) {
        super(titolo, dataPubblicazione, numPagine);
        this.isbn = isbn;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setDataPrestito() {
        this.dataPrestito = LocalDate.now().plusMonths(2);
    }

    public String toString() {
        String s = "";

        s = super.toString();
        s += "Codice ISBN: " + isbn + "\n";
        
        return s;
    }
}
