package Modellek;

public class Konferencia extends Esemeny {

    private String host;
    private String tematika;

    public Konferencia(int index, int letszam, String idopont, String helyszin,
                       String host, String tematika) {

        super(index, "Konferencia", letszam, idopont, helyszin);
        this.host = host;
        this.tematika = tematika;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Host: " + host +
                ", Tematika: " + tematika;
    }
}