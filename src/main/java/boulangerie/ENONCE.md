# Exercice : La boulangerie

## Contexte

Une boulangerie exporte les tickets de la journée dans un fichier texte. Chaque ligne correspond à un ticket, et contient les prix des articles achetés, séparés par des espaces.

Exemple d'export :

```
3 4 5

1 2
x 4
10 15
-1 5
```

Le patron veut savoir combien de tickets sont **PETIT**, **MOYEN** ou **GROS**, et combien de lignes sont inexploitables.

## Règles

- Une **ligne vide** est ignorée.
- Une ligne est **invalide** si elle contient un mot (`x`), un décimal (`3.5`) ou un nombre négatif (`-1`). Elle est ignorée aussi.
- Sinon, le **total** du ticket est la somme de ses prix.
- La **catégorie** dépend du total :

| Total | Catégorie |
|---|---|
| moins de 10 | `PETIT` |
| de 10 à 20 (inclus) | `MOYEN` |
| plus de 20 | `GROS` |

## Fichiers fournis

- `Boulangerie.java` : méthodes à compléter (`// TODO`)
- `src/test/java/boulangerie/BoulangerieTest.java` : tests JUnit 5 / AssertJ à lancer, **sans les modifier**

## Consigne

Avance **étape par étape**. Lance les tests après chaque étape : `mvn test` (ou le bouton ▶ de `BoulangerieTest` dans l'IDE).

### Étape 1 : `lire`

Découpe le texte complet en un tableau de lignes.

| Entrée | Résultat |
|---|---|
| `"a\nb"` | `{"a", "b"}` |
| `"a\n\nb"` | `{"a", "", "b"}` (la ligne vide est gardée) |

### Étape 2 : `parser`

Transforme **une ligne** en tableau d'entiers. Renvoie `null` si la ligne est vide ou invalide.

| Entrée | Résultat |
|---|---|
| `"3 4 5"` | `{3, 4, 5}` |
| `"  2   6 "` | `{2, 6}` |
| `"   "` | `null` |
| `"x 4"` | `null` |
| `"3.5 2"` | `null` |
| `"-1 5"` | `null` |

### Étape 3 : `total`

Calcule la somme des prix d'un ticket.

| Entrée | Résultat |
|---|---|
| `{3, 4, 5}` | `12` |
| `{7}` | `7` |

### Étape 4 : `categorie`

Renvoie la catégorie selon le total.

| Entrée | Résultat |
|---|---|
| `9` | `"PETIT"` |
| `10` | `"MOYEN"` |
| `20` | `"MOYEN"` |
| `21` | `"GROS"` |

### Étape 5 : `resumer`

Assemble le tout. À partir du texte complet, renvoie `{nbPetit, nbMoyen, nbGros, nbIgnorees}`.

Sur l'exemple du début :

| Ligne | Total | Résultat |
|---|---|---|
| `3 4 5` | 12 | MOYEN |
| *(vide)* | | ignorée |
| `1 2` | 3 | PETIT |
| `x 4` | | ignorée |
| `10 15` | 25 | GROS |
| `-1 5` | | ignorée |

Résultat attendu : `{1, 1, 1, 3}`

## Indices

<details>
<summary>Étape 1</summary>

Une méthode de `String` découpe selon un séparateur. Quel est le séparateur entre deux lignes ?

</details>

<details>
<summary>Étape 2</summary>

- Enlève les espaces autour de la ligne **avant** de tester si elle est vide.
- Pour séparer les nombres malgré plusieurs espaces, regarde `split("\\s+")`.
- La conversion peut échouer : pense à `try/catch`.
- Un nombre négatif se convertit sans erreur, il faut le tester à part.

</details>

<details>
<summary>Étape 3</summary>

Une boucle avec un accumulateur suffit.

</details>

<details>
<summary>Étape 4</summary>

Attention aux bornes : 10 et 20 sont dans quelle catégorie ?

</details>

<details>
<summary>Étape 5</summary>

Réutilise les 4 méthodes précédentes. Ne réécris rien.

</details>

## Objectif final

Quand tu lances `mvn test`, tous les tests doivent être verts :

```
Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
```

## Bonus

1. Ajoute une catégorie `VIDE` pour les tickets dont le total vaut `0`.
2. Que se passe-t-il avec une ligne contenant `99999999999` ? Corrige le problème.
3. Ajoute une méthode qui renvoie le **plus gros ticket** de la journée.