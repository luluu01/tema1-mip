package org.example;

import java.util.Locale;

public sealed abstract class Produs permits Mancare, Bautura, Pizza {
    private final String nume;
    private final double pret;

    public Produs(String nume, double pret) {
        this.nume = nume;
        this.pret = pret;
    }

    public String getNume() {
        return nume;
    }

    public double getPret() {
        return pret;
    }

    public abstract String cantitate();

    @Override
    public String toString() {
        return nume + " - " + String.format(Locale.ROOT, "%.2f RON", pret) + " - " + cantitate();
    }
}
