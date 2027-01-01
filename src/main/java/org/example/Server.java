package org.example;

import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Server {

    public static void main(String[] args) throws Exception {
        GrundyCache cache = new GrundyCache();
        cache.createTableIfMissing();
        // Hosts tell the app which port to use through PORT. Locally it stays 7070.
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "7070"));
        createApp(cache).start("0.0.0.0", port);
    }

static Javalin createApp(GrundyCache cache) {
    Javalin app = Javalin.create(config -> {
        config.staticFiles.add("/public", io.javalin.http.staticfiles.Location.CLASSPATH);
    });

        app.get("/health", ctx -> ctx.result("ok"));

        app.get("/grundy/kayles", ctx -> {
            String rowsText = ctx.queryParam("rows");
            if (rowsText == null || rowsText.isBlank()) {
                throw new BadRequestResponse("Missing 'rows'. Example: /grundy/kayles?rows=4,3");
            }

            List<Integer> rows;
            try {
                rows = parseRows(rowsText);
            } catch (NumberFormatException e) {
                throw new BadRequestResponse("'rows' must be whole numbers separated by commas, like 4,3");
            }

            int total = 0;
            for (int row : rows) {
                if (row < 0) {
                    throw new BadRequestResponse("Row sizes can't be negative.");
                }
                total = total + row;
            }
            if (total > 40) {
                throw new BadRequestResponse("Too many pins in total (max 40).");
            }

            String key = keyOf(rows);
            Optional<Integer> cached = cache.get("kayles", key);

            int value;
            boolean fromCache;
            if (cached.isPresent()) {
                value = cached.get();
                fromCache = true;
            } else {
                value = new MemoGrundy<>(new Kayles()).grundy(rows);
                cache.put("kayles", key, value);
                fromCache = false;
            }

            ctx.json(Map.of(
                    "game", "kayles",
                    "rows", rows,
                    "grundy", value,
                    "cached", fromCache
            ));
        });

        app.get("/grundy/nim", ctx -> {
            String pilesText = ctx.queryParam("piles");
            if (pilesText == null || pilesText.isBlank()) {
                throw new BadRequestResponse("Missing 'piles'. Example: /grundy/nim?piles=3,5");
            }

            List<Integer> piles;
            try {
                piles = parseRows(pilesText);
            } catch (NumberFormatException e) {
                throw new BadRequestResponse("'piles' must be whole numbers separated by commas, like 3,5");
            }

            for (int pile : piles) {
                if (pile < 0 || pile > 10) {
                    throw new BadRequestResponse("Each pile must be between 0 and 10.");
                }
            }
            if (piles.size() > 4) {
                throw new BadRequestResponse("At most 4 piles are allowed.");
            }

            String key = keyOf(piles);
            Optional<Integer> cached = cache.get("nim", key);
            int value;
            boolean fromCache;
            if (cached.isPresent()) {
                value = cached.get();
                fromCache = true;
            } else {
                value = new MemoGrundy<>(new Nim()).grundy(piles);
                cache.put("nim", key, value);
                fromCache = false;
            }
            ctx.json(Map.of("game", "nim", "piles", piles, "grundy", value, "cached", fromCache));
        });


    return app;    }

    // Turns the text "4,3" into the list [4, 3]
    static List<Integer> parseRows(String text) {
        List<Integer> rows = new ArrayList<>();
        for (String piece : text.split(",")) {
            rows.add(Integer.parseInt(piece));
        }
        return rows;
    }

    // Turns [3, 2] into "2,3". Sorted, so [2,3] and [3,2] share one cache entry.
    static String keyOf(List<Integer> rows) {
        List<Integer> sorted = new ArrayList<>(rows);
        Collections.sort(sorted);

        String key = "";
        for (int row : sorted) {
            if (!key.isEmpty()) {
                key = key + ",";
            }
            key = key + row;
        }
        return key;
    }
}