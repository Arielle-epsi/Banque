package org.sebsy.banque.app;

import org.sebsy.banque.modele.AdressePostale;
import org.sebsy.banque.modele.Titulaire;
import org.sebsy.banque.modele.Compte;

public class Main {

    public static void main(String[] args) {

        AdressePostale adresse =
                new AdressePostale(12, "rue Racine", "44000", "Nantes");

        Titulaire titulaire =
                new Titulaire("Diallo", "Awa", adresse);

        Compte c1 = new Compte("FR-001", titulaire, 100.0);
        Compte c2 = new Compte("FR-002", titulaire, 200.0);
        Compte c3 = new Compte("FR-003", titulaire, 300.0);

        c1.deposer(50);
        c1.retirer(20);

        c2.deposer(100);
        c2.retirer(50);

        c3.deposer(30);
        c3.retirer(10);

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        System.out.println(Compte.getNbComptes() + " comptes créés");
    }
}
