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
    @Test
    void kaylesSingleRow() {
        Kayles kayles = new Kayles();
        int[] expected = {0, 1, 2, 3, 1, 4, 3, 2, 1, 4};
        for (int n = 1; n < expected.length; n++) {
            assertEquals(expected[n], Grundy.grundy(kayles, List.of(n)));
        }
    }

    @Test
    void kaylesSum() {
        Kayles kayles = new Kayles();
        // rows of 2 and 3: Grundy values 2 and 3, and 2 XOR 3 = 1
        assertEquals(1, Grundy.grundy(kayles, List.of(2, 3)));
    }
    @Test
    void memoMatchesPlainGrundy() {
        Kayles kayles = new Kayles();
        for (int n = 1; n <= 9; n++) {
            MemoGrundy<List<Integer>> memo = new MemoGrundy<>(kayles);
            assertEquals(Grundy.grundy(kayles, List.of(n)), memo.grundy(List.of(n)));
        }
    }

    @Test
    void kaylesLargeRow() {
        MemoGrundy<List<Integer>> memo = new MemoGrundy<>(new Kayles());
        assertEquals(7, memo.grundy(List.of(30)));
    }
}