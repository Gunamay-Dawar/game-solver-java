# Dev log

Bugs and surprises I hit while building this, and what I did about them.

## 1. Infinite recursion in the subtraction game
**What happened:** The program crashed with a StackOverflowError when I ran the subtraction game.
**Cause:** In `SubtractionGame.moves` I added `s` (the amount to subtract) to the list instead of `position - s`. From position 1, the move "subtract 1" led back to position 1, so `grundy` kept calling itself and never reached a position with no moves.
**Fix:** Changed it to `position - s`.

## 2. Kayles(50) never finished
**What happened:** I ran Kayles with 50 pins and the program never printed a result.
**Cause:** The memo treated `[2, 3]` and `[3, 2]` as different positions even though they are the same game, so it kept solving the same positions again in different orders.
**Fix:** Added a `canonical` method that sorts the rows before the memo lookup. After that, Kayles(30) took about 50 ms (single run).

## 3. Benchmark numbers kept changing
**What happened:** The naive solver's time for the same input changed a lot between runs. For 8 pins I saw 19 ms in one run and 89 ms in another.
**Cause:** Java's JIT compiler is still warming up on short runs, and other programs on my laptop add noise.
**What I did about it:** The README labels the results as a single run and approximate. A better fix would be to run each case several times and report the median.

## 4. Postgres driver 42.7.9 would not resolve
**What happened:** After adding the Postgres driver to pom.xml, IntelliJ showed "Cannot resolve org.postgresql:postgresql:42.7.9" and the Maven panel was empty. Running the cache code gave "No suitable driver found".
**What I tried:** Reloading Maven and adding the project again, which created duplicate game-solver-java projects.
**Fix:** Changed the version in pom.xml to 42.7.4 and reloaded Maven. After that GrundyCache ran and printed Optional[2] for the saved position and Optional.empty for the missing one.
**Next time:** If a dependency won't resolve, try an older version first and just reload Maven. Don't add the project again, because that made duplicate projects.