package org.sebsy.banque.app;

import org.sebsy.banque.modele.AdressePostale;
import org.sebsy.banque.modele.Titulaire;

public class Main {

    public static void afficher(Titulaire t) {
        AdressePostale a = t.getAdresse();

        if (a == null) {
            System.out.println(t.getPrenom() + " " + t.getNom()
                    + ", adresse inconnue");
        } else {
            System.out.println(t.getPrenom() + " " + t.getNom() + ", "
                    + a.getNumero() + " " + a.getRue() + " "
                    + a.getCodePostal() + " " + a.getVille());
        }
    }

    public static void main(String[] args) {
        AdressePostale adresse1 =
                new AdressePostale(12, "rue Racine", "44000", "Nantes");

        AdressePostale adresse2 =
                new AdressePostale(5, "rue Victor Hugo", "75000", "Paris");

        Titulaire t1 = new Titulaire("Diallo", "Awa", adresse1);
        Titulaire t2 = new Titulaire("Martin", "Paul", adresse2);
        Titulaire t3 = new Titulaire("Dupont", "Marie", adresse2);
        Titulaire t5 = new Titulaire("Durand", "Sophie", null);

        afficher(t1);
        afficher(t2);
        afficher(t3);
        afficher(t5);
    }
}
