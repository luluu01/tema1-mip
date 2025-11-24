package org.example;

public final class Mancare extends Produs {
    private final int gramaj;
    private final boolean vegetarian;

    public Mancare(String nume, double pret, int gramaj, boolean vegetarian) {
        super(nume, pret);
        this.gramaj = gramaj;
        this.vegetarian = vegetarian;
    }

    @Override
    public String cantitate() {
        return "Gramaj: " + gramaj + "g";
    }

    public boolean esteVegetarian() {
        return vegetarian;
    }
}
