package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class Meniu {
    private final Map<String, List<Produs>> categorii = new LinkedHashMap<>();

    public void adaugaProdus(String categorie, Produs produs) {
        categorii.computeIfAbsent(categorie, k -> new ArrayList<>()).add(produs);
    }

    public List<Produs> getToateProdusele() {
        return categorii.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public List<Produs> getProduseDinCategorie(String categorie) {
        return categorii.getOrDefault(categorie, new ArrayList<>());
    }

    public void afiseazaMeniu() {
        System.out.println("−−− Meniul Restaurantului „" + Config.get().getNumeRestaurant() + "” −−−");
        for (String categorie : categorii.keySet()) {
            System.out.println("[" + categorie + "]");
            for (Produs p : categorii.get(categorie)) {
                System.out.println("> " + p);
            }
            System.out.println();
        }
        System.out.println("−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−");
    }

    public List<Produs> getPreparateleVegetariene() {
        return getToateProdusele().stream()
                .filter(p -> p instanceof Mancare m && m.esteVegetarian())
                .sorted(Comparator.comparing(Produs::getNume))
                .collect(Collectors.toList());
    }

    public double getPretMediuCategoria(String categorie) {
        return getProduseDinCategorie(categorie).stream()
                .mapToDouble(Produs::getPret)
                .average()
                .orElse(0.0);
    }

    public boolean existaPreparatPestePret(double prag) {
        return getToateProdusele().stream()
                .anyMatch(p -> p.getPret() > prag);
    }

    public Optional<Produs> cautaProdus(String nume) {
        return getToateProdusele().stream()
                .filter(p -> p.getNume().equalsIgnoreCase(nume))
                .findFirst(); // returnează Optional<Produs>
    }

    public void exportaMeniuInJSON(String numeFisier) {
        try {
            com.google.gson.Gson gson = new com.google.gson.GsonBuilder()
                    .setPrettyPrinting() // JSON
                    .create();

            java.io.FileWriter writer = new java.io.FileWriter(numeFisier);
            gson.toJson(categorii, writer);
            writer.close();

            System.out.println("Meniul a fost exportat cu succes în: " + numeFisier);

        } catch (Exception e) {
            System.out.println("Eroare la exportul meniului în JSON.");
        }
    }


}
