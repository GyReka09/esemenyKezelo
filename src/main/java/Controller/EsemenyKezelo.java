package Controller;

import Modellek.Esemeny;

import java.util.*;

public class EsemenyKezelo {

    private Map<Integer, Esemeny> esemenyek = new HashMap<>();

    // Létrehozás
    public void esemenyLetrehozas(Esemeny esemeny) {

        if (esemenyek.containsKey(esemeny.getIndex())) {
            throw new IllegalArgumentException("Hiba: Az index már létezik!");
        }

        esemenyek.put(esemeny.getIndex(), esemeny);
    }

    // Lekérdezés index alapján
    public Esemeny esemenyLekerdezesIndexAlapjan(int index) {
        return esemenyek.get(index);
    }

    // Lekérdezés típus alapján
    public List<Esemeny> esemenyLekerdezesTipusAlapjan(String tipus) {

        List<Esemeny> talalatok = new ArrayList<>();

        for (Esemeny e : esemenyek.values()) {
            if (e.getTipus().equalsIgnoreCase(tipus)) {
                talalatok.add(e);
            }
        }

        return talalatok;
    }

    // Összes listázása
    public List<Esemeny> esemenyekListazasa() {
        return new ArrayList<>(esemenyek.values());
    }
}