package org.example;

import java.util.Locale;

class ProdusCantitate {
    private final Produs produs;
    private final int cantitate;

    public ProdusCantitate(Produs produs, int cantitate) {
        this.produs = produs;
        this.cantitate = cantitate;
    }

    public Produs getProdus() {
        return produs;
    }

    public int getCantitate() {
        return cantitate;
    }

    public double calculeazaSubtotal() {
        return produs.getPret() * cantitate;
    }

    @Override
    public String toString() {
        return cantitate + " x " + produs.getNume() + " = " +
                String.format(Locale.ROOT, "%.2f RON", calculeazaSubtotal());
    }
}
