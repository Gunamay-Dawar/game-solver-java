package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Nim nim = new Nim();
        System.out.println(Grundy.grundy(nim, List.of(3)));        // expect 3
        System.out.println(Grundy.grundy(nim, List.of(3, 5)));     // expect 6
        System.out.println(Grundy.grundy(nim, List.of(1, 2, 3)));  // expect 0
        System.out.println(Grundy.grundy(nim, List.of(5, 3, 1)));  // expect 7

        SubtractionGame game = new SubtractionGame(List.of(1, 3, 4));
        for (int n = 0; n <= 14; n++) {
            System.out.println(n + " -> " + Grundy.grundy(game, n));
        }
        long start = System.nanoTime();
        int g = Grundy.grundy(new Kayles(), List.of(10));
        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.println("Kayles(10) = " + g + " took " + ms + " ms");

        long start2 = System.nanoTime();
        int g2 = new MemoGrundy<>(new Kayles()).grundy(List.of(10));
        long ms2 = (System.nanoTime() - start2) / 1_000_000;
        System.out.println("Memo Kayles(10) = " + g2 + " took " + ms2 + " ms");

        long start3 = System.nanoTime();
        int g3 = new MemoGrundy<>(new Kayles()).grundy(List.of(30));
        long ms3 = (System.nanoTime() - start3) / 1_000_000;
        System.out.println("Memo Kayles(30) = " + g3 + " took " + ms3 + " ms");
    }

}