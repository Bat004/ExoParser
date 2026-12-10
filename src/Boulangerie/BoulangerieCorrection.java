package Boulangerie;

public class BoulangerieCorrection {

    // ÉTAPE 1 : découper le texte complet en lignes
    static String[] lire(String entree) {
        return entree.split("\n");
    }

    // ÉTAPE 2 : transformer UNE ligne texte en tableau d'entiers
    // renvoie null si la ligne est vide ou invalide (mot, décimal, négatif)
    static int[] parser(String ligne) {
        String propre = ligne.trim();
        if (propre.isEmpty()) return null;

        String[] morceaux = propre.split("\\s+");
        int[] prix = new int[morceaux.length];
        try {
            for (int i = 0; i < morceaux.length; i++) {
                prix[i] = Integer.parseInt(morceaux[i]);
                if (prix[i] < 0) return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }
        return prix;
    }

    // ÉTAPE 3 : somme des prix d'un ticket
    static int total(int[] prix) {
        int somme = 0;
        for (int p : prix) somme += p;
        return somme;
    }

    // ÉTAPE 4 : catégorie selon le total
    static String categorie(int total) {
        if (total < 10) return "PETIT";
        if (total <= 20) return "MOYEN";
        return "GROS";
    }

}