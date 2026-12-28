package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;


public class Kayles implements Game<List<Integer>> {

    @Override
    public List<List<Integer>> moves(List<Integer> position) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < position.size(); i++) {
            int n = position.get(i);

            // knock down 1 pin: row i splits into a and n-1-a
            for (int a = 0; a <= n - 1; a++) {
                result.add(replace(position, i, a, n - 1 - a));
            }
            for (int a = 0; a <= n - 2; a++) {
                result.add(replace(position, i, a, n - 2 - a));
            }
        }
        return result;
    }

    private List<Integer> replace(List<Integer> position, int i, int left, int right) {
        List<Integer> copy = new ArrayList<>(position);
        copy.remove(i);
        if (left > 0) copy.add(left);
        if (right > 0) copy.add(right);
        return copy;
    }

    @Override
    public List<Integer> canonical(List<Integer> position) {
        List<Integer> copy = new ArrayList<>(position);
        Collections.sort(copy);
        return copy;
    }
}   