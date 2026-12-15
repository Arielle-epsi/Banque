package org.sebsy.banque.app;

import org.sebsy.banque.modele.AdressePostale;
import org.sebsy.banque.modele.Titulaire;

public class Main {

    public static void afficher(Titulaire t) {

        if (t.adresse == null) {
            System.out.println(t.prenom + " " + t.nom + ", adresse inconnue");
        } else {
            System.out.println(
                t.prenom + " " + t.nom + ", " +
                t.adresse.numero + " " + t.adresse.rue + " " +
                t.adresse.codePostal + " " + t.adresse.ville
            );
        }
    }

    public static void main(String[] args) {

        AdressePostale adresse1 = new AdressePostale();
        adresse1.numero = 12;
        adresse1.rue = "rue Racine";
        adresse1.codePostal = "44000";
        adresse1.ville = "Nantes";

        AdressePostale adresse2 = new AdressePostale();
        adresse2.numero = 5;
        adresse2.rue = "rue Victor Hugo";
        adresse2.codePostal = "75000";
        adresse2.ville = "Paris";

        Titulaire t1 = new Titulaire();
        t1.nom = "Diallo";
        t1.prenom = "Awa";
        t1.adresse = adresse1;

        Titulaire t2 = new Titulaire();
        t2.nom = "Martin";
        t2.prenom = "Paul";
        t2.adresse = adresse2;

        Titulaire t3 = new Titulaire();
        t3.nom = "Dupont";
        t3.prenom = "Marie";
        t3.adresse = adresse2;

        afficher(t1);
        afficher(t2);
        afficher(t3);

        Titulaire alias = t1;
        alias.prenom = "Fatou";
        System.out.println(t1.prenom);

        t2.adresse.rue = "avenue de la République";
        afficher(t3);

        Titulaire quatrieme = new Titulaire();
        quatrieme.nom = "Diallo";
        quatrieme.prenom = "Fatou";
        quatrieme.adresse = adresse1;

        System.out.println(alias == t1);
        System.out.println(t1 == quatrieme);

        Titulaire cinquieme = new Titulaire();
        cinquieme.nom = "Durand";
        cinquieme.prenom = "Sophie";

        afficher(cinquieme);
    }
}
