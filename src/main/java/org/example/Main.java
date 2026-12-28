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
    }
}