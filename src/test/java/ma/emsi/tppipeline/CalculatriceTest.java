package ma.emsi.tppipeline;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatriceTest {

    private final Calculatrice calculatrice = new Calculatrice();

    @Test
    void testerAddition() {
        assertEquals(10, calculatrice.additionner(5, 5));
    }

    @Test
    void testerSoustraction() {
        assertEquals(5, calculatrice.soustraire(10, 5));
    }

    @Test
    void testerMultiplication() {
        assertEquals(20, calculatrice.multiplier(4, 5));
    }

    @Test
    void testerDivision() {
        assertEquals(5.0, calculatrice.diviser(10, 2));
    }

    @Test
    void testerDivisionParZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculatrice.diviser(10, 0));
    }
}
