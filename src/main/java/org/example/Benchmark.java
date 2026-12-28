package org.example;

import java.util.List;

public class Benchmark {

    public static void main(String[] args) {
        System.out.println("game,size,naive_us,memo_us");
        Kayles kayles = new Kayles();
        for (int n = 5; n <= 10; n++) {
            int size = n;
            long naive = time(() -> Grundy.grundy(kayles, List.of(size)));
            long memo = time(() -> new MemoGrundy<>(kayles).grundy(List.of(size)));
            System.out.println("Kayles," + size + "," + naive + "," + memo);
        }

        System.out.println("game,size,memo_us");
        for (int n = 10; n <= 40; n += 10) {
            int size = n;
            long memo = time(() -> new MemoGrundy<>(new Kayles()).grundy(List.of(size)));
            System.out.println("Kayles," + size + "," + memo);
        }
    }

    // Runs the given task once and returns how many microseconds it took.
    static long time(Runnable task) {
        long start = System.nanoTime();
        task.run();
        long end = System.nanoTime();
        return (end - start) / 1000;
    }
}