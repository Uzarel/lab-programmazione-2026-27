package forme;

/** Una forma geometrica con un nome; le misure le calcolano le sottoclassi. */
public abstract class Forma
        implements Misurabile {

    private static int contatore = 0;

    private final String nome;

    public Forma(String nome) {
        this.nome = nome;
        contatore++;
    }

    public static int getContatore() {
        return contatore;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "forma " + nome;
    }
}
