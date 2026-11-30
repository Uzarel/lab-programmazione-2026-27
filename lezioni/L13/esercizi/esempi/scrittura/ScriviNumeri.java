import java.io.FileNotFoundException;
import java.io.PrintWriter;

/** Scrive i numeri di un array in numeri.txt, uno per riga. */
public class ScriviNumeri {

    public static void main(String[] args)
            throws FileNotFoundException {
        int[] v = { 7, 4, 9, 2, 5 };
        PrintWriter out = new PrintWriter("numeri.txt");
        for (int x : v) {
            out.println(x);   // come System.out
        }
        out.close();
        System.out.println("scritti " + v.length);
    }
}
