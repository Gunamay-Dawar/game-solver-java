package org.example;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MemoGrundy<S> {

    private final Game<S> game;
    private final Map<S, Integer> memo = new HashMap<>();

    public MemoGrundy(Game<S> game) {
        this.game = game;
    }

    public int grundy(S position) {
        S key = game.canonical(position);

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        Set<Integer> reachable = new HashSet<>();
        for (S next : game.moves(position)) {
            reachable.add(grundy(next));
        }
        int result = Grundy.mex(reachable);

        memo.put(key, result);
        return result;
    }
}