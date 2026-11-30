import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/** Una rubrica: contatti sempre in ordine, su una lista concatenata. */
public class Rubrica {

    private Nodo<Contatto> testa;
    private int quanti;

    public Rubrica() {
        testa = null;
        quanti = 0;
    }

    public int size() {
        return quanti;
    }

    /** Inserisce c al posto giusto. */
    public void aggiungi(Contatto c) {
        Nodo<Contatto> q = new Nodo<>(c);
        Nodo<Contatto> prima = null;   // ultimo <= c
        Nodo<Contatto> temp = testa;
        while (temp != null
                && temp.dato.compareTo(c) <= 0) {
            prima = temp;
            temp = temp.prossimo;
        }
        q.prossimo = temp;   // primo > c, o null
        if (prima == null) {
            testa = q;   // in testa
        } else {
            prima.prossimo = q;   // dopo prima
        }
        quanti++;
    }

    /** Aggiunge i contatti del file CSV, uno per riga. */
    public void carica(String nomeFile)
            throws FileNotFoundException {
        try (Scanner in = new Scanner(new File(nomeFile))) {
            while (in.hasNextLine()) {
                aggiungi(Contatto.daRiga(in.nextLine()));
            }
        }
    }

    /** Scrive tutti i contatti sul file CSV, in ordine. */
    public void salva(String nomeFile)
            throws FileNotFoundException {
        try (PrintWriter out = new PrintWriter(nomeFile)) {
            Nodo<Contatto> temp = testa;
            while (temp != null) {
                out.println(temp.dato.toRiga());
                temp = temp.prossimo;
            }
        }
    }

    /** Un contatto per riga. */
    @Override
    public String toString() {
        String s = "";
        Nodo<Contatto> temp = testa;
        while (temp != null) {
            s += temp.dato + "\n";
            temp = temp.prossimo;
        }
        return s;
    }
}
