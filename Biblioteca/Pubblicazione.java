import java.time.LocalDate;

public abstract class Pubblicazione {
    protected int id;
    protected static int n;
    protected String titolo;
    protected LocalDate dataPubblicazione;
    protected int numPagine;

    protected LocalDate dataPrestito;

    public Pubblicazione(String titolo, LocalDate dataPubblicazione, int numPagine) {
        this.titolo = titolo;
        this.dataPubblicazione = dataPubblicazione;
        this.numPagine = numPagine;
        this.id = ++n;
    }

    public int getId() {
        return id;
    }
    public String getTitolo() {
        return titolo;
    }
    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }
    public LocalDate getDataPubblicazione() {
        return dataPubblicazione;
    }
    public void setDataPubblicazione(LocalDate dataPubblicazione) {
        this.dataPubblicazione = dataPubblicazione;
    }
    public int getNumPagine() {
        return numPagine;
    }
    public void setNumPagine(int numPagine) {
        this.numPagine = numPagine;
    }

    public abstract void setDataPrestito();

    public LocalDate getDataPrestito() {
        return dataPrestito;
    }

    public void restituzione() {
        this.dataPrestito = null;
    }
    
    public String toString() {
        return "ID: " + id + "\nTitolo: " + titolo + "\nData di pubblicazione: " + dataPubblicazione
                + "\nNumero di pagine: " + numPagine + "\n";
    }
    
}