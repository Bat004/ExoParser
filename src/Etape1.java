public class Etape1 {

    static String voir(String s) {
        return "\"" + s + "\"";
    }

    public static void main(String[] args) {
        String ligne = "  1   2   7 8 9  ";

        System.out.println("=== ÉTAPE 1 : trim() ===");
        System.out.println("avant : " + voir(ligne));

        String propre = ligne.trim();

        System.out.println("après : " + voir(propre));
    }
}