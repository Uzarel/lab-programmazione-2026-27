import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** Legge voti.txt, una riga per esame (nome,voto), e stampa la media. */
public class MediaVoti {

    public static void main(String[] args)
            throws FileNotFoundException {
        Scanner in = new Scanner(new File("voti.txt"));
        int somma = 0;
        int quanti = 0;
        while (in.hasNextLine()) {   // un'altra riga?
            String riga = in.nextLine();   // "Analisi,28"
            String[] campi = riga.split(",");   // "Analisi", "28"
            somma += Integer.parseInt(campi[1]);
            quanti++;
        }
        in.close();
        System.out.printf("media di %d voti: %.2f%n",
                quanti, (double) somma / quanti);
    }
}
