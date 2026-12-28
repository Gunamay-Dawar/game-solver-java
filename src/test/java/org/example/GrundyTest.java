package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GrundyTest {

    @Test
    void nimEqualsXor() {
        Nim nim = new Nim();
        assertEquals(6, Grundy.grundy(nim, List.of(3, 5)));
        assertEquals(0, Grundy.grundy(nim, List.of(1, 2, 3)));
    }

    @Test
    void subtractionGame134() {
        SubtractionGame game = new SubtractionGame(List.of(1, 3, 4));
        int[] expected = {0, 1, 0, 1, 2, 3, 2, 0, 1, 0, 1, 2, 3, 2, 0};
        for (int n = 0; n < expected.length; n++) {
            assertEquals(expected[n], Grundy.grundy(game, n));
        }
    }
}