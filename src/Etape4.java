import java.util.Arrays;

public class Etape4 {

    public static void main(String[] args) {
        String[] morceaux = {"1", "2", "7", "8", "9"};

        System.out.println("=== ÉTAPE 4 : conversion ===");
        System.out.println("morceaux (texte) : " + Arrays.toString(morceaux));

        int[] nombres = new int[morceaux.length];
        for (int i = 0; i < morceaux.length; i++) {
            nombres[i] = Integer.parseInt(morceaux[i]);
        }

        System.out.println("nombres (int)    : " + Arrays.toString(nombres));
        System.out.println("somme            : " + (nombres[0] + nombres[1]));
    }
}
