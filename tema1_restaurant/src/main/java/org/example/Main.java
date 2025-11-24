package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@FunctionalInterface
interface RegulaReducere {
    double aplicaReducere(double total, List<ProdusCantitate> produse);
}

public class Main {
    public static void main(String[] args) {

        Meniu meniu = new Meniu();
        meniu.adaugaProdus("Aperitive", new Mancare("Bruschetta", 18.0, 120, true));
        meniu.adaugaProdus("Fel Principal", new Mancare("Pizza Margherita", 45.0, 450, true));
        meniu.adaugaProdus("Fel Principal", new Mancare("Paste Carbonara", 52.5, 400, false));
        meniu.adaugaProdus("Desert", new Mancare("Tiramisu", 20.0, 150, true));
        meniu.adaugaProdus("Băuturi Răcoritoare", new Bautura("Limonada", 15.0, 400));
        meniu.adaugaProdus("Băuturi Răcoritoare", new Bautura("Apa Plata", 8.0, 500));
        meniu.adaugaProdus("Băuturi Alcoolice", new Bautura("Vin Rosu", 28.0, 200));


        meniu.afiseazaMeniu();
        meniu.exportaMeniuInJSON("meniu_export.json");


        System.out.println("Preparatele vegetariene (alfabetic):");
        meniu.getPreparateleVegetariene().forEach(p -> System.out.println("> " + p));

        double pretMedieDesert = meniu.getPretMediuCategoria("Desert");
        System.out.printf("\nPreț mediu Desert: %.2f RON\n", pretMedieDesert);

        boolean existaScump = meniu.existaPreparatPestePret(100.0);
        System.out.println("\nExistă preparat cu preț mai mare de 100 RON? " + (existaScump ? "Da" : "Nu"));


        Comanda comanda = new Comanda();
        comanda.adaugaProdus(meniu.getProduseDinCategorie("Fel Principal").get(0), 1);
        comanda.adaugaProdus(meniu.getProduseDinCategorie("Fel Principal").get(1), 1);
        comanda.adaugaProdus(meniu.getProduseDinCategorie("Băuturi Răcoritoare").get(0), 2);

        Pizza customPizza = new Pizza.Builder("subțire", "sos de roșii", 30)
                .adaugaTopping("Mozzarella", 5)
                .adaugaTopping("Ciuperci", 4)
                .adaugaTopping("Salam picant", 6)
                .build();
        comanda.adaugaProdus(customPizza, 1);


        // Lambda pentru reducere Happy Hour (20% la bauturi)
        comanda.setRegula((total, produse) -> {
            double reducere = 0;
            for (ProdusCantitate pc : produse) {
                if (pc.getProdus() instanceof Bautura) {
                    reducere += pc.calculeazaSubtotal() * 0.20;
                }
            }
            return total - reducere;
        });

        comanda.afiseazaComanda();

        Optional<Produs> gresit = meniu.cautaProdus("Piza Margheritta");

        gresit.ifPresentOrElse(
                p -> System.out.println("Produs gasit: " + p),
                () -> System.out.println("Produsul cautat nu a fost gasit.")
        );

    }
}
// comanda.setRegula((total, produse) -> total * 0.90); // Valentine's
