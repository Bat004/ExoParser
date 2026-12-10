public class Etape2 {

    public static void main(String[] args) {
        String propre = "" ;

        System.out.println("=== ÉTAPE 2 : vide ? ===");
        System.out.println("ligne : \"" + propre + "\"");
        System.out.println("isEmpty() : " + propre.isEmpty());

        if (propre.isEmpty()) {
            System.out.println("-> rien à parser, on s'arrête ici");
        } else {
            System.out.println("-> il y a du contenu, on continue");
        }
    }
}