import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

/** Copia il file args[0] nel file args[1], riga per riga: tre risorse. */
public class Copia {

    public static void main(String[] args)
            throws IOException {
        try (FileReader f = new FileReader(args[0]);
                BufferedReader in = new BufferedReader(f);
                PrintWriter out = new PrintWriter(args[1])) {
            String riga = in.readLine();
            while (riga != null) {
                out.println(riga);
                riga = in.readLine();
            }
        }   // chiude out, poi in, poi f
    }
}
