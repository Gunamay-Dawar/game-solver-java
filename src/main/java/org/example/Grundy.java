package org.example;

import java.util.HashSet;
import java.util.Set;

public class Grundy {

    public static <S> int grundy(Game<S> game, S position) {
        Set<Integer> reachable = new HashSet<>();
        for (S next : game.moves(position)) {
            reachable.add(grundy(game, next));
        }
        return mex(reachable);
    }

    static int mex(Set<Integer> values) {
        int n = 0;
        while ( values.contains(n) )
        {
            n = n + 1;
        }
        return (n);
    }
}