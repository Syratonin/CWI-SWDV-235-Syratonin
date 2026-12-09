
package edu.cwi;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;

import org.junit.jupiter.api.Test;

import static io.javalin.apibuilder.ApiBuilder.*;
import static org.junit.jupiter.api.Assertions.*;

class TransactionControllerTests {

    // Create an app without starting a server manually
    Javalin app = Javalin.create(config -> {
        config.routes.apiBuilder(() -> {
            crud("/transactions/{id}", new TransactionController());
        });
    });

    @Test
    void empty_transaction_returns_404() {

        JavalinTest.test(app, (server, client) -> {

            var response = client.get("/transactions/1");

            assertEquals(404, response.code());

        });
    }
}