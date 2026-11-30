import java.io.FileWriter;
import java.io.IOException;

/** Aggiunge una riga in fondo a log.txt, senza perdere le altre. */
public class Aggiungi {

    public static void main(String[] args)
            throws IOException {
        String nome = "log.txt";
        FileWriter f = new FileWriter(nome, true);
        f.write("argomenti: " + args.length + "\n");
        f.close();
    }
}
