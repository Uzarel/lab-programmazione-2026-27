import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** LeggiNumeri con la chiusura garantita da finally: funziona, ma e' scomodo. */
public class ConFinally {

    public static void main(String[] args)
            throws FileNotFoundException {
        String nome = "numeri.txt";
        Scanner in = null;   // fuori dal try
        try {
            in = new Scanner(new File(nome));
            int somma = 0;
            while (in.hasNextInt()) {
                somma += in.nextInt();
            }
            System.out.println("somma " + somma);
        } finally {
            if (in != null) {   // apertura fallita?
                in.close();
            }
        }
    }
}
