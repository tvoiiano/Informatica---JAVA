import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Pubblicazione> libreria;

    public Biblioteca() {
        this.libreria = new ArrayList<>();
    }

    public ArrayList<Pubblicazione> getLibreria() {
        return libreria;
    }

    public void aggiungiPubblicazione(Pubblicazione p) {
        libreria.add(p);
    }

    public void rimuoviPubblicazione(Pubblicazione p) {
        libreria.remove(p);
    }

    public String cercaEPresta(Pubblicazione p) {
        if(libreria.contains(p)) {
            if(p.dataPrestito != null) {
                return ("Il libro è previsto di essere restituito in questa data: " + p.getDataPrestito() + "\n");
            }
            p.setDataPrestito();
            return "Libro preso in prestito.\n";
        }
        return "Libro non presente in libreria.\n";
    }

    public void restituzione(Pubblicazione p) {
        libreria.remove(p);

        p.restituzione();
    }

    public String toString() {
        String s = "";

        for(Pubblicazione x: libreria) {
            s += x.getId() + ". " + x.getTitolo() + "\n";
            if(x.dataPrestito != null) {
                s += "Data previsto di restituzione: " + x.getDataPrestito();
            }
        }

        return s;
    }

}
