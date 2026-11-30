import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** Prova ad aprire un file che non c'e' e gestisce l'eccezione. */
public class Apri {

    public static void main(String[] args) {
        String nome = "manca.txt";
        try {
            Scanner in = new Scanner(new File(nome));
            System.out.println("aperto " + nome);
            in.close();
        } catch (FileNotFoundException e) {
            System.out.println("non aperto: "
                    + e.getMessage());
        }
        System.out.println("fine");
    }
}
