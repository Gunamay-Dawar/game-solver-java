## Results
Kayles, single row of n pins (milliseconds, single run on a MacBook, so treat as approximate):

| Pins | Naive | Memoized |
|------|-------|----------|
| 8    | 89 ms | 0.3 ms |
| 9    | 327 ms | 0.2 ms |
| 10   | 985 ms | 0.2 ms |

Memoized only (the naive solver cannot finish these):

| Pins | Memoized |
|------|----------|
| 20   | 6 ms |
| 30   | 47 ms |
| 40   | 308 ms |