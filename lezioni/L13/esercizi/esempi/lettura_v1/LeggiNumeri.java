import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** Legge gli interi di numeri.txt e ne stampa quanti sono e la somma. */
public class LeggiNumeri {

    public static void main(String[] args)
            throws FileNotFoundException {
        Scanner in = new Scanner(new File("numeri.txt"));
        int quanti = 0;
        int somma = 0;
        while (in.hasNextInt()) {   // un altro intero?
            somma += in.nextInt();   // come da tastiera
            quanti++;
        }
        in.close();
        System.out.println(quanti + " numeri");
        System.out.println("somma " + somma);
    }
}
