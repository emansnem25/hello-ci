package com.formation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    void additionFonctionne() {
        assertEquals(5, calc.additionner(2, 3));
    }

    @Test
    void multiplicationFonctionne() {
        assertEquals(6, calc.multiplier(2, 3));
    }
}
