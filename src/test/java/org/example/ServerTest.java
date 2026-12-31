package org.example;

import io.javalin.testtools.JavalinTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServerTest {

    @Test
    void healthReturnsOk() {
        JavalinTest.test(Server.createApp(new GrundyCache()), (server, client) -> {
            var response = client.get("/health");
            assertEquals(200, response.code());
            assertEquals("ok", response.body().string());
        });
    }

    @Test
    void kaylesWithoutRowsIsBadRequest() {
        JavalinTest.test(Server.createApp(new GrundyCache()), (server, client) -> {
            var response = client.get("/grundy/kayles");
            assertEquals(400, response.code());
            assertTrue(response.body().string().contains("Missing 'rows'"));
        });
    }
    @Test
    void kaylesReturnsCorrectGrundy() {
        JavalinTest.test(Server.createApp(new GrundyCache()), (server, client) -> {
            var response = client.get("/grundy/kayles?rows=4,3");
            assertEquals(200, response.code());
            assertTrue(response.body().string().contains("\"grundy\":2"));
        });

    }

    @Test
    void nimReturnsCorrectGrundy() {
        JavalinTest.test(Server.createApp(new GrundyCache()), (server, client) -> {
            var response = client.get("/grundy/nim?piles=3,5");
            assertEquals(200, response.code());
            assertTrue(response.body().string().contains("\"grundy\":6"));
        });
    }

    @Test
    void nimRejectsTooManyPiles() {
        JavalinTest.test(Server.createApp(new GrundyCache()), (server, client) -> {
            var response = client.get("/grundy/nim?piles=1,1,1,1,1");
            assertEquals(400, response.code());
            assertTrue(response.body().string().contains("At most 4 piles"));
        });
    }

    @Test
    void kaylesRejectsNonNumbers() {
        JavalinTest.test(Server.createApp(new GrundyCache()), (server, client) -> {
            var response = client.get("/grundy/kayles?rows=abc");
            assertEquals(400, response.code());
        });
    }
    
}