package org.example;

import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import java.util.ArrayList;
import java.util.List;

public class    Server {
    public static void main(String[] args) {
        Javalin app = Javalin.create();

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
            // or if the total number of pins across all rows is more than 40

            int value = new MemoGrundy<>(new Kayles()).grundy(rows);
            ctx.result("Grundy value of " + rows + " is " + value);
        });
        app.start(7070);
    }

    // Turns the text "4,3" into the list [4, 3]
    static List<Integer> parseRows(String text) {
        List<Integer> rows = new ArrayList<>();
        for (String piece : text.split(",")) {
            rows.add(Integer.parseInt(piece));
        }
        return rows;
    }
}