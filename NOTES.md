# TP 01 - Des classes à soi

## Etape 6 - Prediction

Le programme ne compile pas car le champ numero n'est pas public.
Il est inaccessible depuis le package app.

## Etape 6 - Message obtenu

src\org\sebsy\banque\app\Main.java:8: error: numero is not public in AdressePostale; cannot be accessed from outside package
        siege.numero = 12;
             ^
1 error

## Étape 10 — Résultat de l'exécution

Awa Diallo, 12 rue Racine 44000 Nantes
Paul Martin, 5 rue Victor Hugo 75000 Paris
Marie Dupont, 5 rue Victor Hugo 75000 Paris

Nombre d'objets AdressePostale créés : 2
Nombre d'objets Titulaire créés : 3

## Étape 11 — Alias et références

Code ajouté :
Titulaire alias = t1;
alias.prenom = "Fatou";
System.out.println(t1.prenom);

Résultat :
Fatou

Explication :
alias et t1 désignent le même objet Titulaire.
Modifier le prénom avec alias modifie donc également
le prénom visible à travers t1.

## Étape 12 — Adresse partagée

Code ajouté :
t2.adresse.rue = "avenue de la République";
afficher(t3);

Résultat :
Marie Dupont, 5 avenue de la République 75000 Paris

Explication :
t2 et t3 partagent le même objet AdressePostale.
La modification de l'adresse avec t2 est donc visible
également avec t3.

## Étape 13 — Comparaison des références

Résultats :
alias == t1 : true
t1 == quatrieme : false

Explication :
alias et t1 désignent le même objet.
quatrieme est un nouvel objet, même si ses informations
sont identiques à celles de t1.
L'opérateur == compare les références des objets.

## Étape 14 — NullPointerException

Erreur obtenue :

Exception in thread "main" java.lang.NullPointerException:
Cannot read field "numero" because "<parameter1>.adresse" is null

at org.sebsy.banque.app.Main.afficher(Main.java:9)
at org.sebsy.banque.app.Main.main(Main.java:69)

Explication :
Le cinquième titulaire ne possède pas d'adresse.
Sa référence adresse vaut null.
La méthode afficher() tente d'accéder au champ numero
d'une adresse qui n'existe pas.

## Étape 15 — Correction de la NullPointerException

Correction :
La méthode afficher() vérifie si t.adresse == null.

Si l'adresse est absente :
Elle affiche "adresse inconnue".

Sinon :
Elle affiche les informations de l'adresse.

Résultat :
Sophie Durand, adresse inconnue

Le programme s'exécute maintenant sans erreur.

## Étape 15 — Correction de la NullPointerException

Correction :
La méthode afficher() vérifie si t.adresse == null.

Si l'adresse est absente :
Elle affiche "adresse inconnue".

Sinon :
Elle affiche les informations de l'adresse.

Résultat :
Sophie Durand, adresse inconnue

Le programme s'exécute maintenant sans erreur.

# TP 02 - Le compte qui dit non

## Étape 1 - Encapsulation

Les champs de AdressePostale et Titulaire sont privés et final.
Des constructeurs permettent d'initialiser les objets.
Des accesseurs get permettent de lire les informations.
Aucun setter n'est utilisé.

## Étape 2 - Validation du titulaire

Le constructeur de Titulaire refuse un nom null ou vide.
Il lance IllegalArgumentException avec le message :
nom obligatoire

## Étape 3 - Adaptation de Main

Main a été adapté pour utiliser les constructeurs et les accesseurs.
Les anciens exemples qui modifiaient directement les champs ont été retirés.
Les erreurs de compilation rencontrées concernaient notamment
l'accès à des champs privés et l'utilisation des constructeurs.

Résultat : Main compile et affiche les quatre titulaires correctement.

## Étapes 4 à 8 - Constructeurs de Compte

La classe Compte possède les champs numero, titulaire et solde.
Le constructeur à deux paramètres délègue au constructeur à trois paramètres
avec un solde initial de 0.0 grâce à this(numero, titulaire, 0.0).

Après l'ajout du constructeur à deux paramètres, l'appel new Compte()
ne compile plus car aucun constructeur sans argument n'existe.
Après l'ajout du constructeur à trois paramètres, le même appel reste invalide :
les deux constructeurs exigent des arguments.

Le fichier temporaire TestCompte.java a été supprimé.

## Étapes 11 à 13 - Validation et encapsulation du compte

Le constructeur refuse :
- un numéro null ou vide ;
- un titulaire null ;
- un solde initial négatif.

Les champs de Compte sont privés.
numero et titulaire sont final.
Les méthodes getNumero(), getTitulaire() et getSolde()
permettent de consulter les informations.
Aucun setter pour le solde n'est fourni.

La méthode deposer(montant) refuse les montants inférieurs ou égaux à zéro.

## Étape 14 - Retrait négatif

Dans la première version, retirer() refusait uniquement
un montant supérieur au solde.
Un retrait de -20 sur un compte à 100.0 augmentait donc le solde à 120.0.

Correction :
retirer() refuse maintenant les montants inférieurs ou égaux à zéro,
ainsi que les retraits supérieurs au solde.

## Étape 15 - Exceptions

Test avec l'argument negatif :

Exception in thread "main" java.lang.IllegalArgumentException: montant du retrait invalide
    at org.sebsy.banque.modele.Compte.retirer(Compte.java:50)
    at org.sebsy.banque.app.Refus.main(Refus.java:18)

Test avec l'argument solde :

Exception in thread "main" java.lang.IllegalArgumentException: solde initial negatif
    at org.sebsy.banque.modele.Compte.<init>(Compte.java:21)
    at org.sebsy.banque.app.Refus.main(Refus.java:32)

Explication :
Les lignes commençant par at indiquent les endroits
où l'exception a été déclenchée et où elle s'est propagée.
<init> désigne le constructeur de la classe Compte.

## Étape 17 - Affichage du compte

La méthode toString() est redéfinie avec l'annotation @Override.
Elle affiche le numéro, le solde et la devise EUR.

Résultat vérifié :

FR-001 : 150.0 EUR


# TP 02 - Partie avancée

## Étapes 9 et 10 - Ordre des constructeurs

L'appel this(...) doit obligatoirement être la première instruction
d'un constructeur. Une instruction d'affichage ou l'accès à solde
avant cet appel provoque une erreur de compilation.

## Étape 16 - Affichage par défaut

Sans redéfinition de toString(), Java affiche le nom de la classe
et une représentation de l'objet, par exemple :
org.sebsy.banque.modele.Compte@6b95977

## Étape 18 - Compteur static

Un attribut static est partagé par toutes les instances de la classe.
Le compteur nbComptes est incrémenté uniquement après validation
des données du compte.

## Étape 19 - Trois comptes

Résultat :

FR-001 : 130.0 EUR
FR-002 : 250.0 EUR
FR-003 : 320.0 EUR
3 comptes créés

Chaque compte reçoit un dépôt et un retrait.

## Étapes 20 à 23 - Passage par valeur

Résultat :

FR-001 : 150.0 EUR
FR-001 : 150.0 EUR
FR-001 : 150.0 EUR
2 comptes créés

crediter modifie l'objet partagé et son solde.
remplacer change uniquement la copie locale de la référence.
vider met uniquement la référence locale à null.
La variable c de main continue donc de désigner le compte FR-001.

