package org.example;

import java.util.ArrayList;
import java.util.List;

public class Nim implements Game<List<Integer>> {

    @Override
    public List<List<Integer>> moves(List<Integer> position) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < position.size() ; i++) {
            for (int k = 0; k < position.get(i); k++) {
                List<Integer> copy = new ArrayList<>(position);
                copy.set(i, k);
                result.add(copy);
            }
        }
        return result;
    }
}