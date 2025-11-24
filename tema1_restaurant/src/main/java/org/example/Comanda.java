package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class Comanda {
    private static final double TVA = Config.get().getTva();
    private final List<ProdusCantitate> produseComandate = new ArrayList<>();
    private RegulaReducere regula = (total, produse) -> total; // Fara reducere implicit

    public void setRegula(RegulaReducere regula) {
        this.regula = regula;
    }

    public void adaugaProdus(Produs produs, int cantitate) {
        for (ProdusCantitate pc : produseComandate) {
            if (pc.getProdus().getNume().equalsIgnoreCase(produs.getNume())) {
                int nouaCantitate = pc.getCantitate() + cantitate;
                produseComandate.set(produseComandate.indexOf(pc), new ProdusCantitate(produs, nouaCantitate));
                return;
            }
        }
        produseComandate.add(new ProdusCantitate(produs, cantitate));
    }

    public double calculeazaTotalFaraTVA() {
        double total = 0;
        for (ProdusCantitate pc : produseComandate) {
            total += pc.calculeazaSubtotal();
        }
        return regula.aplicaReducere(total, produseComandate);
    }

    public double calculeazaTotalCuTVA() {
        return calculeazaTotalFaraTVA() * (1 + TVA);
    }

    public void afiseazaComanda() {
        System.out.println("−−− Comanda Clientului −−−");
        for (ProdusCantitate pc : produseComandate) {
            System.out.println("> " + pc);
        }
        System.out.printf(Locale.ROOT, "\nSubtotal: %.2f RON", calculeazaTotalFaraTVA());
        System.out.printf(Locale.ROOT, "\nTVA (9%%): %.2f RON", calculeazaTotalFaraTVA() * TVA);
        System.out.printf(Locale.ROOT, "\nTotal de plată: %.2f RON\n", calculeazaTotalCuTVA());
        System.out.println("−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−−");
    }
}
