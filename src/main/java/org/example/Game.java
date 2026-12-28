package org.example;

import java.util.List;

public interface Game<S> {
    List<S> moves(S position);

    // Default: a position is already in its simplest form.
    // Games can override this to treat equivalent positions as the same.
    default S canonical(S position) {
        return position;
    }
}