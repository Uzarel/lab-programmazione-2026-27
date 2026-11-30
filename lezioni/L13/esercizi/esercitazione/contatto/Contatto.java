/** Un contatto della rubrica: immutabile, in ordine per cognome e nome. */
public class Contatto
        implements Comparable<Contatto> {

    private final String nome;
    private final String cognome;
    private final String telefono;

    public Contatto(String nome, String cognome,
            String telefono) {
        this.nome = nome;
        this.cognome = cognome;
        this.telefono = telefono;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getTelefono() {
        return telefono;
    }

    /** Per cognome; a parita' di cognome, per nome. */
    @Override
    public int compareTo(Contatto altro) {
        int c = cognome.compareTo(altro.cognome);
        if (c != 0) {
            return c;
        }
        return nome.compareTo(altro.nome);
    }

    @Override
    public String toString() {
        return cognome + " " + nome + ": " + telefono;
    }

    /** La riga CSV: nome,cognome,telefono. */
    public String toRiga() {
        return nome + "," + cognome + "," + telefono;
    }

    /** Il contatto descritto da una riga CSV. */
    public static Contatto daRiga(String riga) {
        String[] campi = riga.split(",");
        if (campi.length != 3) {
            throw new IllegalArgumentException(
                    "riga non valida: " + riga);
        }
        return new Contatto(campi[0], campi[1], campi[2]);
    }
}
