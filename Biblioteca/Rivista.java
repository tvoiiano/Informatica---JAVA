import java.time.LocalDate;

public class Rivista extends Pubblicazione{
    private boolean isPatinata;

    public Rivista(String titolo, LocalDate dataPubblicazione, int numPagine, boolean isPatinata) {
        super(titolo, dataPubblicazione, numPagine);
        this.isPatinata = isPatinata;
    }

    public boolean isPatinata() {
        return isPatinata;
    }

    public void setPattinata(boolean isPatinata) {
        this.isPatinata = isPatinata;
    }

    public void setDataPrestito() {
        this.dataPrestito = LocalDate.now().plusMonths(1);
    }

    public String toString() {
        String s = "";

        s = super.toString();
        s += "Patinata? " + isPatinata + "\n";
        
        return s;
    }
}
