# game-solver-java

![CI](https://github.com/Gunamay-Dawar/game-solver-java/actions/workflows/ci.yml/badge.svg)

Live demo: https://game-solver-java.onrender.com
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

## Why Postgres

**Why a database?** A HashMap lives in the program's memory, so when the server stops running it's gone and everything gets solved from scratch again. A database keeps the answers on disk.

**Would a HashMap have been just as fast?** Yes, for this project it would have been about as fast, or a bit faster, since it has no database call. Postgres is not faster. What it gives me is that the answers survive when the server stops.

**What I learned:** I learned how to create a table in Postgres and use a primary key.

## Database design

The table `grundy_cache` has the primary key `(game, position_key)`. Entries in a primary key have to be unique, so the table can't hold the same row twice. `ON CONFLICT DO NOTHING` makes duplicate inserts get skipped without an error.

The key includes the game name because different games can share the same position text. Kayles `3,4` has the answer 2 and Nim `3,4` has the answer 7, so they need separate rows.

## Running the tests

Postgres.app must be running first, because the API tests use the real cache. In IntelliJ, click the green triangle next to `ServerTest` and choose Run 'ServerTest'. All 6 tests should pass.

## 2026-12-31: Postgres driver 42.7.9 would not resolve
What happened: After adding the Postgres driver to pom.xml, IntelliJ showed "Cannot resolve org.postgresql:postgresql:42.7.9" and the Maven panel was empty. Running the cache code gave "No suitable driver found".

What I tried: Reloading Maven and adding the project again, which created duplicate game-solver-java projects.
What fixed it: Changing the version in pom.xml to 42.7.4 and reloading Maven. After that GrundyCache ran and printed

Live demo: https://game-solver-java.onrender.com

The demo runs on Render's free plan, so the first visit after some idle time can take around a minute while the server wakes up. The answers are stored in a Postgres database on Neon.