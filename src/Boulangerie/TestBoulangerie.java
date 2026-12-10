package Boulangerie;

import java.util.Arrays;
import java.util.Objects;

public class TestBoulangerie {

    static int ok = 0, ko = 0;

    static void verifier(String nom, Object obtenu, Object attendu) {
        boolean bon = Objects.deepEquals(obtenu, attendu);
        if (bon) ok++; else ko++;
        System.out.println((bon ? "OK  " : "KO  ") + nom
                + (bon ? "" : "  obtenu=" + aff(obtenu) + "  attendu=" + aff(attendu)));
    }

    static String aff(Object o) {
        if (o instanceof int[] t) return Arrays.toString(t);
        if (o instanceof String[] t) return Arrays.toString(t);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        String entree = """
            3 4 5

            1 2
            x 4
            10 15
            -1 5
            """;

        System.out.println("--- Étape 1 : lire ---");
        verifier("2 lignes", Boulangerie.lire("a\nb"), new String[]{"a", "b"});
        verifier("ligne vide gardée", Boulangerie.lire("a\n\nb").length, 3);

        System.out.println("--- Étape 2 : parser ---");
        verifier("simple", Boulangerie.parser("3 4 5"), new int[]{3, 4, 5});
        verifier("espaces multiples", Boulangerie.parser("  2   6 "), new int[]{2, 6});
        verifier("vide", Boulangerie.parser("   "), null);
        verifier("mot", Boulangerie.parser("x 4"), null);
        verifier("décimal", Boulangerie.parser("3.5 2"), null);
        verifier("négatif", Boulangerie.parser("-1 5"), null);

        System.out.println("--- Étape 3 : total ---");
        verifier("somme", Boulangerie.total(new int[]{3, 4, 5}), 12);
        verifier("un seul", Boulangerie.total(new int[]{7}), 7);

        System.out.println("--- Étape 4 : categorie ---");
        verifier("petit", Boulangerie.categorie(9), "PETIT");
        verifier("borne 10", Boulangerie.categorie(10), "MOYEN");
        verifier("borne 20", Boulangerie.categorie(20), "MOYEN");
        verifier("gros", Boulangerie.categorie(21), "GROS");

        System.out.println("\n" + ok + " OK / " + ko + " KO");
    }
}