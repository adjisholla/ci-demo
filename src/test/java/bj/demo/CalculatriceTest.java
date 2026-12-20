
package bj.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatriceTest {

    @Test
    void additionPositive() {
        assertEquals(5, new Calculatrice().additionner(2, 3));
    }

    @Test
    void additionNegative() {
        assertEquals(1, new Calculatrice().additionner(-2, 3));
    }

}
