package org.sebsy.banque.app;

import org.sebsy.banque.modele.AdressePostale;
import org.sebsy.banque.modele.Titulaire;
import org.sebsy.banque.modele.Compte;

public class Refus {

    public static void main(String[] args) {
        AdressePostale adresse =
                new AdressePostale(12, "rue Racine", "44000", "Nantes");

        Titulaire titulaire =
                new Titulaire("Diallo", "Awa", adresse);

        Compte compte = new Compte("FR-001", titulaire, 100.0);

        switch (args[0]) {
            case "decouvert":
                compte.retirer(150);
                break;

            case "negatif":
                compte.retirer(-20);
                break;

            case "depot":
                compte.deposer(0);
                break;

            case "solde":
                new Compte("FR-002", titulaire, -5);
                break;

            default:
                System.out.println("Argument inconnu");
        }
    }
}
