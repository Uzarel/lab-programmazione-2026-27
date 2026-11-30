import java.io.FileNotFoundException;

/** Carica rubrica.csv, aggiunge un contatto, salva e ricarica. */
public class ProvaRubrica {

    public static void main(String[] args)
            throws FileNotFoundException {
        Rubrica r = new Rubrica();
        r.carica("rubrica.csv");
        System.out.print(r);
        System.out.println("contatti: " + r.size());
        r.aggiungi(new Contatto("Marco", "Esposito",
                "3471122334"));
        r.salva("ordinata.csv");
        Rubrica copia = new Rubrica();
        copia.carica("ordinata.csv");
        System.out.print(copia);
        System.out.println("contatti: " + copia.size());
        try {
            copia.carica("manca.csv");
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
