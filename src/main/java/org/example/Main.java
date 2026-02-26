package org.example;

import Controller.EsemenyKezelo;
import Modellek.Dolgozat;
import Modellek.Konferencia;
import Nezet.View;

public class Main {

    public static void main(String[] args) {

        EsemenyKezelo service = new EsemenyKezelo();

        Dolgozat d1 = new Dolgozat(1, 25, "2026-03-10", "101-es terem",
                "Matematika", "Kovács Péter");

        Konferencia k1 = new Konferencia(2, 100, "2026-04-12", "Díszterem",
                "Nagy Anna", "Mesterséges Intelligencia");

        service.esemenyLetrehozas(d1);
        service.esemenyLetrehozas(k1);

        System.out.println("Összes esemény:");
        service.esemenyekListazasa().forEach(System.out::println);

        System.out.println("\nLekérdezés index alapján:");
        System.out.println(service.esemenyLekerdezesIndexAlapjan(1));

        System.out.println("\nLekérdezés típus alapján:");
        service.esemenyLekerdezesTipusAlapjan("Dolgozat")
                .forEach(System.out::println);


        EsemenyKezelo kezelo = new EsemenyKezelo();
        View view = new View(kezelo);

        view.menu();
    }
    
}