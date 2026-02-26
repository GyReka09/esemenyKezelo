package Modellek;

public class Dolgozat extends Esemeny {

    private String tantargy;
    private String tanar;

    public Dolgozat(int index, int letszam, String idopont, String helyszin,
                    String tantargy, String tanar) {

        super(index, "Dolgozat", letszam, idopont, helyszin);
        this.tantargy = tantargy;
        this.tanar = tanar;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Tantárgy: " + tantargy +
                ", Tanár: " + tanar;
    }
}