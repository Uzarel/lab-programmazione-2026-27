import java.io.FileNotFoundException;
import java.io.PrintWriter;

/** Scrive senza chiudere: il file viene creato, ma resta vuoto. */
public class SenzaClose {

    public static void main(String[] args)
            throws FileNotFoundException {
        String nome = "vuoto.txt";
        PrintWriter out = new PrintWriter(nome);
        out.println("questa resta nel buffer");
        // manca out.close()
    }
}
