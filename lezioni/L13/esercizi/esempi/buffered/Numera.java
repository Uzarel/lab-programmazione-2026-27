import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

/** Copia note.txt in numerate.txt mettendo il numero davanti a ogni riga. */
public class Numera {

    public static void main(String[] args)
            throws IOException {
        FileReader f = new FileReader("note.txt");
        BufferedReader in = new BufferedReader(f);
        PrintWriter out = new PrintWriter("numerate.txt");
        int n = 0;
        String riga = in.readLine();   // null se finito
        while (riga != null) {
            n++;
            out.println(n + ": " + riga);
            riga = in.readLine();   // la prossima
        }
        in.close();
        out.close();
        System.out.println("righe copiate: " + n);
    }
}
