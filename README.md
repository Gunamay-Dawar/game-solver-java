# Game Solver

A combinatorial game solver in Java that computes Grundy values (Sprague-Grundy theorem) for impartial games, with tests and benchmarks.

## What it does
- Computes the Grundy value of any position in a game that implements the `Game<S>` interface
- Games implemented so far: Nim, a subtraction game, Kayles
- Memoized solver with position canonicalization (sorting equivalent rows)
- JUnit tests check results against independently computed known sequences

## Results
Kayles, single row of n pins (microseconds, one run on a MacBook):

| Pins | Naive | Memoized |
|------|-------|----------|
| 8    | 19,080 | 432 |
| 9    | 156,348 | 214 |
| 10   | 839,140 | 330 |

Memoized only (the naive solver cannot finish these):

| Pins | Memoized |
|------|----------|
| 20   | TBD |
| 30   | TBD |
| 40   | TBD |

## Roadmap
REST API, Postgres caching, web frontend, Docker deployment.