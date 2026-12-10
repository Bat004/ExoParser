import java.util.Arrays;

public class Etape3 {

    public static void main(String[] args) {
        String propre = "1   2  x 7 8 9";
        System.out.println("=== ÉTAPE 3 : split ===");
        System.out.println("ligne : \"" + propre + "\"");

        String[] morceaux = propre.split("\\s+");

        System.out.println("morceaux : " + Arrays.toString(morceaux));
        System.out.println("nombre de morceaux : " + morceaux.length);
    }
}