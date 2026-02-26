package Modellek;

public abstract class Esemeny {

    private int index;
    private String tipus;
    private int letszam;
    private String idopont;
    private String helyszin;

    public Esemeny(int index, String tipus, int letszam, String idopont, String helyszin) {
        this.index = index;
        this.tipus = tipus;
        this.letszam = letszam;
        this.idopont = idopont;
        this.helyszin = helyszin;
    }

    public int getIndex() {
        return index;
    }

    public String getTipus() {
        return tipus;
    }

    public int getLetszam() {
        return letszam;
    }

    public String getIdopont() {
        return idopont;
    }

    public String getHelyszin() {
        return helyszin;
    }

    @Override
    public String toString() {
        return "Index: " + index +
                ", Típus: " + tipus +
                ", Létszám: " + letszam +
                ", Időpont: " + idopont +
                ", Helyszín: " + helyszin;
    }
}