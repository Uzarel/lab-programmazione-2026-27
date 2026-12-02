package app;

import forme.Cerchio;
import forme.Forma;
import forme.Rettangolo;

/** Un esempio dei test che verificano le classi consegnate. */
public class TestNascosto {

    public static void verifica(String nome, boolean ok) {
        if (ok) {
            System.out.println("OK      " + nome);
        } else {
            System.out.println("FALLITO " + nome);
        }
    }

    /** Vero se i due numeri differiscono per meno di un millesimo. */
    public static boolean vicini(double a, double b) {
        return Math.abs(a - b) < 0.001;
    }

    public static void main(String[] args) {
        int prima = Forma.getContatore();
        Forma c = new Cerchio(1);
        Forma r = new Rettangolo(2, 5);
        verifica("area di Cerchio",
                vicini(c.area(), Math.PI));
        verifica("perimetro di Cerchio",
                vicini(c.perimetro(), 2 * Math.PI));
        verifica("area di Rettangolo",
                vicini(r.area(), 10));
        verifica("perimetro di Rettangolo",
                vicini(r.perimetro(), 14));
        verifica("getNome", c.getNome().equals("cerchio"));
        verifica("toString",
                r.toString().equals("forma rettangolo"));
        verifica("contatore",
                Forma.getContatore() == prima + 2);
    }
}
