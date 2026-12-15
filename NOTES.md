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
