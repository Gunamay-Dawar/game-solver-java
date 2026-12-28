package org.example;

import java.util.ArrayList;
import java.util.List;

public class SubtractionGame implements Game<Integer>
{

    private final List<Integer> allowed;

    public SubtractionGame(List<Integer> allowed)
    {
        this.allowed = allowed;
    }

    @Override
    public List<Integer> moves(Integer position)
    {
        List<Integer> result = new ArrayList<>();
        for (int s : allowed)
        {
            if (s <= position)
            {
                result.add(position - s);
            }
        }
        return result;
    }
}