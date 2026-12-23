package org.example;

import java.util.List;

public interface Game<S> {
    List<S> moves(S position);
}