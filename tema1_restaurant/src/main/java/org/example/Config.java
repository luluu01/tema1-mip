package org.example;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileNotFoundException;

public class Config {

    private static Config instance;

    private String numeRestaurant;
    private double tva;

    public static Config get() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    private static Config load() {
        Gson gson = new Gson();

        try {
            InputStream is = Config.class.getClassLoader().getResourceAsStream("config.json");

            if (is == null) {
                throw new FileNotFoundException("Fișierul config.json nu a fost găsit.");
            }

            return gson.fromJson(new InputStreamReader(is), Config.class);

        } catch (FileNotFoundException e) {
            System.out.println("\n Eroare: Fișierul de configurare lipsește.\n"
                    + "Vă rugăm verificați dacă există fișierul config.json în folderul resources.\n");
            return createDefaultConfig();

        } catch (JsonSyntaxException e) {
            System.out.println("\n Eroare: Fișierul de configurare este corupt sau are un format invalid.\n"
                    + "Vă rugăm corectați formatul JSON din config.json.\n");
            return createDefaultConfig();

        } catch (Exception e) {
            System.out.println("\n Eroare necunoscută la citirea configurației.\n");
            return createDefaultConfig();
        }
    }

    // Config de rezervă — aplicația poate continua în mod controlat
    private static Config createDefaultConfig() {
        Config fallback = new Config();
        fallback.numeRestaurant = "Restaurant Necunoscut";
        fallback.tva = 0.09;
        return fallback;
    }

    public String getNumeRestaurant() { return numeRestaurant; }
    public double getTva() { return tva; }
}
