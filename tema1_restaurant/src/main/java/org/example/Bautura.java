package org.example;

public final class Bautura extends Produs {
    private final int volum;

    public Bautura(String nume, double pret, int volum) {
        super(nume, pret);
        this.volum = volum;
    }

    @Override
    public String cantitate() {
        return "Volum: " + volum + "ml";
    }
}
