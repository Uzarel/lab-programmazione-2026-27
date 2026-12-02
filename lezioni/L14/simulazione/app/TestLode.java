package app;

import forme.Cerchio;
import forme.Forma;
import forme.Rettangolo;

/** Un esempio dei test sulla parte facoltativa: equals. */
public class TestLode {

    public static void verifica(String nome, boolean ok) {
        if (ok) {
            System.out.println("OK      " + nome);
        } else {
            System.out.println("FALLITO " + nome);
        }
    }

    public static void main(String[] args) {
        Forma r = new Rettangolo(2, 5);
        Object o = new Rettangolo(2, 5);
        verifica("rettangoli uguali", r.equals(o));
        verifica("rettangoli diversi",
                !r.equals(new Rettangolo(5, 2)));
        verifica("cerchi uguali",
                new Cerchio(3).equals(new Cerchio(3)));
        verifica("rettangolo e cerchio",
                !r.equals(new Cerchio(2)));
        verifica("null", !r.equals(null));
    }
}
