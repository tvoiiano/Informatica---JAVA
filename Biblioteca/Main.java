import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();

        Libro l1 = new Libro("l1", LocalDate.now(), 67, "12345678906767");
        Libro l2 = new Libro("l2", LocalDate.now(), 21, "67676767676767");
        Rivista r1 = new Rivista("r1", LocalDate.now(), 69, false);
        Rivista r2 = new Rivista("r2", LocalDate.now(), 1, true);

        b.aggiungiPubblicazione(l1);
        b.aggiungiPubblicazione(l2);
        b.aggiungiPubblicazione(r1);
        b.aggiungiPubblicazione(r2);

        System.out.println(l1);
        System.out.println(l2);
        System.out.println(r1);
        System.out.println(r2);

        System.out.println(b);

        System.out.println("--------------------------");
        System.out.println("Cerca e prende in prestito\n");

        b.cercaEPresta(l1);
        b.cercaEPresta(r1);
        System.out.println(b);

        System.out.println("Restituzione delle pubblicazioni presi in prestito");
        b.restituzione(l1);

        System.out.println(b);
    }
}
