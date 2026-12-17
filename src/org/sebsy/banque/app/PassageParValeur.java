/*
Résultat obtenu :
FR-001 : 150.0 EUR
FR-001 : 150.0 EUR
FR-001 : 150.0 EUR
2 comptes créés

crediter peut modifier le solde de l'objet partagé avec main.
remplacer et vider ne peuvent pas modifier la référence c dans main,
car Java transmet une copie de la référence à chaque méthode.
*/
package org.sebsy.banque.app;

import org.sebsy.banque.modele.AdressePostale;
import org.sebsy.banque.modele.Titulaire;
import org.sebsy.banque.modele.Compte;

public class PassageParValeur {

    public static void crediter(Compte x) {
        x.deposer(50);
    }

    public static void remplacer(Compte x) {
        x = new Compte("FR-999", x.getTitulaire());
        x.deposer(1000);
    }

    public static void vider(Compte x) {
        x = null;
    }

    public static void main(String[] args) {

        AdressePostale adresse =
                new AdressePostale(12, "rue Racine", "44000", "Nantes");

        Titulaire titulaire =
                new Titulaire("Diallo", "Awa", adresse);

        Compte c = new Compte("FR-001", titulaire, 100.0);

        crediter(c);
        System.out.println(c);

        remplacer(c);
        System.out.println(c);

        vider(c);
        System.out.println(c);

        System.out.println(Compte.getNbComptes() + " comptes créés");
    }
}

