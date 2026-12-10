package Boulangerie;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class TestBoulangerie {

    @Test
    void lireDecoupeLeTexteEnLignes() {
        assertArrayEquals(new String[]{"a", "b"}, Boulangerie.lire("a\nb"));
    }

    @Test
    void lireConserveLesLignesVidesIntermediaires() {
        assertEquals(3, Boulangerie.lire("a\n\nb").length);
    }

    @Test
    void parserUneLigneSimple() {
        assertArrayEquals(new int[]{3, 4, 5}, Boulangerie.parser("3 4 5"));
    }

    @Test
    void parserIgnoreLesEspacesMultiples() {
        assertArrayEquals(new int[]{2, 6}, Boulangerie.parser("  2   6 "));
    }

    @Test
    void parserRetourneNullPourUneLigneVide() {
        assertNull(Boulangerie.parser("   "));
    }

    @Test
    void parserRetourneNullPourUnMot() {
        assertNull(Boulangerie.parser("x 4"));
    }

    @Test
    void parserRetourneNullPourUnDecimal() {
        assertNull(Boulangerie.parser("3.5 2"));
    }

    @Test
    void parserRetourneNullPourUnNombreNegatif() {
        assertNull(Boulangerie.parser("-1 5"));
    }

    @Test
    void totalAdditionneLesPrix() {
        assertEquals(12, Boulangerie.total(new int[]{3, 4, 5}));
    }

    @Test
    void totalAccepteUnSeulPrix() {
        assertEquals(7, Boulangerie.total(new int[]{7}));
    }

    @Test
    void categoriePetitPourUnTotalInferieurA10() {
        assertEquals("PETIT", Boulangerie.categorie(9));
    }

    @Test
    void categorieMoyenAuxBornes10Et20() {
        assertEquals("MOYEN", Boulangerie.categorie(10));
        assertEquals("MOYEN", Boulangerie.categorie(20));
    }

    @Test
    void categorieGrosAuDessusDe20() {
        assertEquals("GROS", Boulangerie.categorie(21));
    }
}
