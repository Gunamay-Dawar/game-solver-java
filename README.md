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

## Running the server
Run `org.example.Server` from IntelliJ. It starts on port 7070.

## API
All endpoints are GET requests.

| Endpoint | Example | Response |
|----------|---------|----------|
| `/health` | `/health` | `ok` |
| `/grundy/kayles?rows=` | `/grundy/kayles?rows=4,3` | `{"game":"kayles","rows":[4,3],"grundy":2}` |
| `/grundy/nim?piles=` | `/grundy/nim?piles=3,5` | `{"game":"nim","piles":[3,5],"grundy":6}` |

Bad input (missing parameter, non-numbers, negative values, over the limits) returns HTTP 400 with a short message.

## Limits, and why
- **Kayles:** at most 40 pins in total. I measured 40 pins at about 0.3 seconds. I haven't measured anything larger, so I stopped there.
- **Nim:** at most 4 piles, each at most 10. The number of positions grows roughly like (pile size + 1) multiplied across the piles, and Nim doesn't sort equivalent positions the way Kayles does, so I kept it small.

## Roadmap
Postgres cache for results, a simple web page, Docker, deployment.