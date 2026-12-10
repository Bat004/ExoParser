public class Etape0 {
    public static void main(String[] args) {
        String ligne = "1 4 5";

        String[] morceaux = ligne.split(" ");

        int a = Integer.parseInt(morceaux[0]);
        int b = Integer.parseInt(morceaux[1]);
        int c = Integer.parseInt(morceaux[2]);

        System.out.println(a + b + c);
    }
}