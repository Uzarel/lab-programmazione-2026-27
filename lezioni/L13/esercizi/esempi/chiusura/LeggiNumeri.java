import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** LeggiNumeri con il try-with-resources: close() lo chiama Java. */
public class LeggiNumeri {

    public static void main(String[] args)
            throws FileNotFoundException {
        String nome = "numeri.txt";
        try (Scanner in = new Scanner(new File(nome))) {
            int somma = 0;
            while (in.hasNextInt()) {
                somma += in.nextInt();
            }
            System.out.println("somma " + somma);
        }   // qui Java chiama in.close()
    }
}
