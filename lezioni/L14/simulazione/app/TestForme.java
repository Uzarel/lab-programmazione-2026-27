package app;

import forme.Cerchio;
import forme.Forma;
import forme.Misurabile;
import forme.Rettangolo;

/** Programma di prova, fornito con il testo: non va modificato. */
public class TestForme {

    public static double areaTotale(Misurabile[] v) {
        double somma = 0;
        for (Misurabile m : v) {
            somma += m.area();
        }
        return somma;
    }

    public static void main(String[] args) {
        Misurabile[] forme = {
            new Rettangolo(3, 4),
            new Cerchio(5),
            new Rettangolo(2, 6)
        };
        for (Misurabile m : forme) {
            System.out.printf(
                    "%s: area %.2f, perimetro %.2f%n",
                    m, m.area(), m.perimetro());
        }
        System.out.printf("area totale: %.2f%n",
                areaTotale(forme));
        System.out.println("forme create: "
                + Forma.getContatore());
    }
}
