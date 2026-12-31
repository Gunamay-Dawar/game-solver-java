package org.example;

import java.util.HashSet;
import java.util.Set;

public class Grundy {

    public static <S> int grundy(Game<S> game, S position) {
        Set<Integer> reachable = new HashSet<>(); // the variable reachable is a set of integers and hashset creates a new object (a non empty set) for the class.
        for (S next : game.moves(position)) // from this current position games.moves(position) returns the positions you can go to form current position. it gives a list adn each element is called using the variable next.
        {
            reachable.add(grundy(game, next)); // for each positon we can reach to, we calculate its grundy value and add it to the set. if 2 positions produce the same grundy value we only add oen of them.
        }
        return mex(reachable); // once we know all the reachable positions we calculate the mex of the set. If there are no positons to reach the loop runs 0 times and the mex of the set is 0 itself.
    }

    static int mex(Set<Integer> values) // the input values is basicially the grundy values of all the positions you can reach to from the given point.

    // Look at all the positions you can move to. Take the smallest whole number (starting at 0) that is missing from their numbers. That's this position's number.
    {
        int n = 0; // it starts from 0 hence we initialise n with 0
        while ( values.contains(n) ) // first checks if 0 is contained in values. if it is we enter the loop. if all numbers from 0-n are in values then n+1 may be the output
        {
            n = n + 1;
        }
        return (n); // returns the mex - minimium excluded value
    }
}