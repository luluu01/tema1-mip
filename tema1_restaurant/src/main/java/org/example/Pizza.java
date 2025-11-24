package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class Pizza extends Produs {

    private final String blat;
    private final String sos;
    private final List<String> toppinguri;

    private Pizza(Builder builder) {
        super(builder.genereazaNumeAutomat(), builder.pret);
        this.blat = builder.blat;
        this.sos = builder.sos;
        this.toppinguri = Collections.unmodifiableList(builder.toppinguri);
    }

    @Override
    public String cantitate() {
        return "Blat: " + blat +
                ", Sos: " + sos +
                ", Toppinguri: " + toppinguri;
    }

    public static class Builder {

        private final String blat;
        private final String sos;
        private double pret;
        private List<String> toppinguri = new ArrayList<>();

        public Builder(String blat, String sos, double pretBaza) {
            this.blat = blat;
            this.sos = sos;
            this.pret = pretBaza;
        }

        public Builder adaugaTopping(String topping, double pretTopping) {
            toppinguri.add(topping);
            pret += pretTopping;   // crește prețul automat
            return this;
        }


        public String genereazaNumeAutomat() {
            StringBuilder sb = new StringBuilder("Pizza cu " + sos + " pe blat " + blat);

            if (!toppinguri.isEmpty()) {
                sb.append(" + ").append(String.join(", ", toppinguri));
            }

            return sb.toString();
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}

