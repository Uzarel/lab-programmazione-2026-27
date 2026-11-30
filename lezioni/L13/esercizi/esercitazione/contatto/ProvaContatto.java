import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/** Scrive due contatti su prova.csv e li rilegge. */
public class ProvaContatto {

    public static void main(String[] args)
            throws FileNotFoundException {
        Contatto a = new Contatto("Anna", "Russo",
                "3331234567");
        Contatto b = new Contatto("Luca", "Russo",
                "0812345678");
        System.out.println(a.compareTo(b));
        System.out.println(a.toRiga());
        String nome = "prova.csv";
        try (PrintWriter out = new PrintWriter(nome)) {
            out.println(a.toRiga());
            out.println(b.toRiga());
        }
        try (Scanner in = new Scanner(new File(nome))) {
            while (in.hasNextLine()) {
                Contatto c = Contatto.daRiga(in.nextLine());
                System.out.println(c);
            }
        }
    }
}
