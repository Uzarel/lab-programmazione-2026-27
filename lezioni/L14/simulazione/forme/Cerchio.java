package forme;

/** Un cerchio, dato il raggio. */
public class Cerchio extends Forma {

    private final double raggio;

    public Cerchio(double raggio) {
        super("cerchio");
        this.raggio = raggio;
    }

    @Override
    public double area() {
        return Math.PI * raggio * raggio;
    }

    @Override
    public double perimetro() {
        return 2 * Math.PI * raggio;
    }

    /** Facoltativo, per la lode: stesso raggio. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Cerchio c = (Cerchio) obj;
        return Double.compare(raggio, c.raggio) == 0;
    }
}
