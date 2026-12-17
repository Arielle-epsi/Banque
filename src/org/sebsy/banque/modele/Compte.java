package org.sebsy.banque.modele;

public class Compte {

    private static int nbComptes = 0;

    private final String numero;
    private final Titulaire titulaire;
    private double solde;

    public Compte(String numero, Titulaire titulaire) {
        this(numero, titulaire, 0.0);
    }

    public Compte(String numero, Titulaire titulaire, double soldeInitial) {
        if (numero == null || numero.isEmpty()) {
            throw new IllegalArgumentException("numero obligatoire");
        }
        if (titulaire == null) {
            throw new IllegalArgumentException("titulaire obligatoire");
        }
        if (soldeInitial < 0) {
            throw new IllegalArgumentException("solde initial negatif");
        }

        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;

        // On compte uniquement les comptes correctement créés.
        nbComptes++;
    }

    public static int getNbComptes() {
        return nbComptes;
    }

    public String getNumero() {
        return numero;
    }

    public Titulaire getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    public void deposer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant du depot invalide");
        }
        solde += montant;
    }

    public void retirer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant du retrait invalide");
        }
        if (montant > solde) {
            throw new IllegalArgumentException("solde insuffisant");
        }
        solde -= montant;
    }

    @Override
    public String toString() {
        return numero + " : " + solde + " EUR";
    }
}
