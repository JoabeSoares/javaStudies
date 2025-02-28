package entities;

import static org.junit.jupiter.api.Assertions.*;

class ActionsTest {

    @org.junit.jupiter.api.Test
    void maiorMenor() {
    }

    @org.junit.jupiter.api.Test
    void sum() {
        Actions actions = new Actions();
        int result = actions.sum(3, 4);
        assertEquals(7, result);
    }

    @org.junit.jupiter.api.Test
    void minus() {
        Actions actions = new Actions();
        int result = actions.minus(3, 4);
        assertEquals(-1, result);
    }

    @org.junit.jupiter.api.Test
    void mult() {
        Actions actions = new Actions();
        int result = actions.mult(3, 4);
        assertEquals(12, result);
    }

    @org.junit.jupiter.api.Test
    void divi() {
        Actions actions = new Actions();
        double result = actions.divi(3, 4);
        assertEquals(0.75, result);
    }
}