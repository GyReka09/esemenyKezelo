package Test;

import Controller.EsemenyKezelo;
import Modellek.Dolgozat;
import Modellek.Esemeny;
import Modellek.Konferencia;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EsemenyKezeloTest {

    private EsemenyKezelo service;

    @BeforeEach
    void init() {
        service = new EsemenyKezelo();
    }

    @Test
    void sikeresLetrehozas() {

        Dolgozat d = new Dolgozat(1, 20,
                "2026-03-10", "101",
                "Matek", "Kovacs");

        service.esemenyLetrehozas(d);

        assertEquals(1, service.esemenyekListazasa().size());
    }

    @Test
    void indexLekerdezesLetezo() {

        Konferencia k = new Konferencia(2, 100,
                "2026", "Aula", "Anna", "AI");

        service.esemenyLetrehozas(k);

        Esemeny talalat = service.esemenyLekerdezesIndexAlapjan(2);

        assertNotNull(talalat);
        assertEquals("Konferencia", talalat.getTipus());
    }

    @Test
    void indexLekerdezesNemLetezo() {

        assertNull(service.esemenyLekerdezesIndexAlapjan(99));
    }

    @Test
    void tipusLekerdezes() {

        service.esemenyLetrehozas(
                new Dolgozat(1, 20, "2026", "101", "Mate", "Kovacs"));

        service.esemenyLetrehozas(
                new Konferencia(2, 50, "2026", "Aula", "Anna", "Tech"));

        List<Esemeny> lista =
                service.esemenyLekerdezesTipusAlapjan("Dolgozat");

        assertEquals(1, lista.size());
    }





}