
### La recette de parsing

| Étape | Commande | Pourquoi |
|---|---|---|
| 1. Découper en lignes | `split("\n")` | une ligne = un ticket potentiel |
| 2. Nettoyer | `trim()` | évite les morceaux vides en début/fin |
| 3. Vérifier | `isEmpty()` | ignore une ligne sans contenu |
| 4. Découper | `split("\\s+")` | sépare les prix |
| 5. Convertir | `Integer.parseInt()` | obtient de vrais nombres |
| 6. Gérer l'erreur | `try/catch (NumberFormatException e)` | ignore une ligne invalide sans planter |

### Les outils pour l'analyse

| Besoin | Outil |
|---|---|
| Parcourir les éléments | `for (int i = 0; i < t.length; i++)` ou `for (int n : t)` |
| Taille d'un tableau | `t.length` |
| Calculer un total | variable `int total = 0;` puis `total += n;` |
| Trouver le plus grand | variable `max`, puis `if (n > max) max = n;` |
| Catégoriser | `if / else if / else` |
| Compter les tickets valides / ignorés | variables compteurs `valides++`, `ignores++` |