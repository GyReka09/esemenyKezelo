package Nezet;

import Modellek.*;
import Controller.EsemenyKezelo;

import java.util.List;
import java.util.Scanner;

public class View {

    private EsemenyKezelo service;
    private Scanner scanner;

    public View(EsemenyKezelo service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void menu() {

        boolean fut = true;

        while (fut) {
            System.out.println("\n==== ESEMÉNY KEZELŐ ====");
            System.out.println("1 - Esemény létrehozása");
            System.out.println("2 - Lekérdezés index alapján");
            System.out.println("3 - Lekérdezés típus alapján");
            System.out.println("4 - Összes esemény listázása");
            System.out.println("0 - Kilépés");

            System.out.print("Választás: ");
            int valasztas = scanner.nextInt();
            scanner.nextLine();

            switch (valasztas) {
                case 1 -> esemenyLetrehozas();
                case 2 -> lekerdezesIndex();
                case 3 -> lekerdezesTipus();
                case 4 -> listazas();
                case 0 -> fut = false;
                default -> System.out.println("Érvénytelen választás!");
            }
        }
    }

    private void esemenyLetrehozas() {

        try {
            System.out.print("Index: ");
            int index = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Létszám: ");
            int letszam = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Időpont: ");
            String idopont = scanner.nextLine();

            System.out.print("Helyszín: ");
            String helyszin = scanner.nextLine();

            System.out.print("Típus (Dolgozat/Konferencia): ");
            String tipus = scanner.nextLine();

            if (tipus.equalsIgnoreCase("Dolgozat")) {

                System.out.print("Tantárgy: ");
                String tantargy = scanner.nextLine();

                System.out.print("Tanár: ");
                String tanar = scanner.nextLine();

                service.esemenyLetrehozas(
                        new Dolgozat(index, letszam, idopont, helyszin, tantargy, tanar)
                );

            } else if (tipus.equalsIgnoreCase("Konferencia")) {

                System.out.print("Host: ");
                String host = scanner.nextLine();

                System.out.print("Tematika: ");
                String tematika = scanner.nextLine();

                service.esemenyLetrehozas(
                        new Konferencia(index, letszam, idopont, helyszin, host, tematika)
                );

            } else {
                System.out.println("Ismeretlen típus!");
                return;
            }

            System.out.println("Esemény sikeresen létrehozva!");

        } catch (Exception e) {
            System.out.println("Hiba: " + e.getMessage());
        }
    }

    private void lekerdezesIndex() {

        System.out.print("Index: ");
        int index = scanner.nextInt();
        scanner.nextLine();

        Esemeny esemeny = service.esemenyLekerdezesIndexAlapjan(index);

        if (esemeny == null) {
            System.out.println("Nincs ilyen esemény!");
        } else {
            System.out.println(esemeny);
        }
    }

    private void lekerdezesTipus() {

        System.out.print("Típus: ");
        String tipus = scanner.nextLine();

        List<Esemeny> lista = service.esemenyLekerdezesTipusAlapjan(tipus);

        if (lista.isEmpty()) {
            System.out.println("Nincs találat!");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private void listazas() {
        List<Esemeny> lista = service.esemenyekListazasa();

        if (lista.isEmpty()) {
            System.out.println("Nincs rögzített esemény.");
        } else {
            lista.forEach(System.out::println);
        }
    }
}