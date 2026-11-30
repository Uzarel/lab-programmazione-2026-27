/** Un nodo della lista concatenata: classe di servizio (lezione 12). */
class Nodo<T> {

    T dato;
    Nodo<T> prossimo;

    Nodo(T dato) {
        this.dato = dato;
        prossimo = null;
    }
}
