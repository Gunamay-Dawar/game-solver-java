# game-solver-java

![CI](https://github.com/Gunamay-Dawar/game-solver-java/actions/workflows/ci.yml/badge.svg)

Live demo: https://game-solver-java.onrender.com

The demo runs on Render's free plan, so the first visit after some idle time can take around a minute while the server wakes up. The answers are stored in a Postgres database on Neon.

## What it is
A Java program that computes the Grundy value of a position in two games, Kayles and Nim. A Grundy value of 0 means the player to move loses against correct play. It has a REST API (Javalin), a plain web page that draws the board and shows the XOR working, and a Postgres cache of solved positions.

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

## Running locally
You need Postgres running with a database called `gamesolver`. The defaults in the code are user `gunamaydawar` with an empty password. The server creates the table on startup.

- **From IntelliJ:** run `org.example.Server`. It starts on port 7070, then open `localhost:7070`.
- **As a jar:** run Maven `package` (IntelliJ: Maven panel, Lifecycle, package), then `java -jar target/game-solver-jar-with-dependencies.jar`.
- **Settings:** the server reads `DB_URL`, `DB_USER`, `DB_PASSWORD` and `PORT` from environment variables. If they are not set it uses the local defaults above.

## API
All endpoints are GET requests.

| Endpoint | Example | Response |
|----------|---------|----------|
| `/health` | `/health` | `ok` |
| `/grundy/kayles?rows=` | `/grundy/kayles?rows=4,3` | `{"game":"kayles","rows":[4,3],"grundy":2,"cached":false}` |
| `/grundy/nim?piles=` | `/grundy/nim?piles=3,5` | `{"game":"nim","piles":[3,5],"grundy":6,"cached":false}` |

`cached` is true when the answer came from the database instead of being solved. Bad input (missing parameter, non-numbers, negative values, over the limits) returns HTTP 400 with a short message.

The web page also accepts a link like `/?game=nim&numbers=3,5`, which fills in the form and solves it.

## Limits, and why
- **Kayles:** at most 40 pins in total. I measured 40 pins at about 0.3 seconds. I haven't measured anything larger, so I stopped there.
- **Nim:** at most 4 piles, each at most 10. The number of positions grows roughly like (pile size + 1) multiplied across the piles, and Nim doesn't sort equivalent positions the way Kayles does, so I kept it small.

## Why Postgres

**Why a database?** A HashMap lives in the program's memory, so when the server stops running it's gone and everything gets solved from scratch again. A database keeps the answers on disk.

**Would a HashMap have been just as fast?** Yes, for this project it would have been about as fast, or a bit faster, since it has no database call. Postgres is not faster. What it gives me is that the answers survive when the server stops.

**What I learned:** I learned how to create a table in Postgres and use a primary key.

## Database design

The table `grundy_cache` has the primary key `(game, position_key)`. Entries in a primary key have to be unique, so the table can't hold the same row twice. `ON CONFLICT DO NOTHING` makes duplicate inserts get skipped without an error.

The key includes the game name because different games can share the same position text. Kayles `3,4` has the answer 2 and Nim `3,4` has the answer 7, so they need separate rows.

## Deployment
- A two-stage `Dockerfile` builds the jar with Maven and then runs it in a smaller Java image. Render builds it from this repo.
- The web service runs on Render's free plan. The database is a separate Postgres on Neon. I used Neon because Render's free database is deleted after 30 days.
- The database settings are environment variables set in Render, so the password is not in the code.
- The free plan puts the server to sleep when idle, which is why the first request can be slow.
- The web service is in Oregon and the database is in Virginia. I did not test whether that matters.

## Tests and CI
There are 12 JUnit tests in total, 6 of them API tests in `ServerTest` that use a real Postgres. In IntelliJ, start Postgres and run the tests from the green triangle next to the test class.

GitHub Actions runs all the tests on every push, with a temporary Postgres container. The workflow creates the table with a `psql` command, because the tests build the app directly and skip the startup that normally creates it. That means the table definition exists in two places.

## Known limitations
- A cached answer took about 214 ms against my local Postgres and about 230 ms against Neon, measured once each in the browser. I don't know why it takes that long. Each request opens a new database connection, which may be part of it, but I have not confirmed that.
- The first request after the Render server woke up took 2210 ms, measured once.
- Each API call opens a new database connection instead of reusing one.

## What I'd add next
- Show every move from a position, with the value each move leads to.
- Reuse database connections.
- Show the winning move for Kayles.