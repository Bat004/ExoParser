package boulangerie;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class BoulangerieTest {
    @Nested
    @DisplayName("Étape 1 : lire")
    class Lire {
        @Test
        @DisplayName("découpe le texte en lignes")
        void decoupe_en_lignes() {
            assertThat(Boulangerie.lire("a\nb"))
                    .containsExactly("a", "b");
        }

        @Test
        @DisplayName("garde les lignes vides")
        void garde_les_lignes_vides() {
            assertThat(Boulangerie.lire("a\n\nb"))
                    .containsExactly("a", "", "b");
        }
    }

    @Nested
    @DisplayName("Étape 2 : parser")
    class Parser {

        @Test
        @DisplayName("convertit une ligne simple")
        void ligne_simple() {
            assertThat(Boulangerie.parser("3 4 5"))
                    .containsExactly(3, 4, 5);
        }

        @Test
        @DisplayName("ignore les espaces multiples")
        void espaces_multiples() {
            assertThat(Boulangerie.parser("  2   6 "))
                    .containsExactly(2, 6);
        }

        @ParameterizedTest(name = "\"{0}\" -> null")
        @DisplayName("renvoie null pour une ligne vide ou invalide")
        @ValueSource(strings = {
                "   ",   // vide
                "x 4",   // mot
                "3.5 2", // décimal
                "-1 5"   // négatif
        })
        void ligne_vide_ou_invalide(String ligne) {
            assertThat(Boulangerie.parser(ligne)).isNull();
        }
    }

    @Nested
    @DisplayName("Étape 3 : total")
    class Total {

        @Test
        @DisplayName("additionne les prix")
        void somme() {
            assertThat(Boulangerie.total(new int[]{3, 4, 5})).isEqualTo(12);
        }

        @Test
        @DisplayName("un seul article")
        void un_seul() {
            assertThat(Boulangerie.total(new int[]{7})).isEqualTo(7);
        }
    }

    @Nested
    @DisplayName("Étape 4 : categorie")
    class Categorie {

        @ParameterizedTest(name = "total {0} -> {1}")
        @CsvSource({
                "9,  PETIT",
                "10, MOYEN",
                "20, MOYEN",
                "21, GROS"
        })
        void categorie_selon_le_total(int total, String attendue) {
            assertThat(Boulangerie.categorie(total)).isEqualTo(attendue);
        }
    }
}
