
package edu.cwi;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;

import org.junit.jupiter.api.Test;

import static io.javalin.apibuilder.ApiBuilder.*;
import static org.junit.jupiter.api.Assertions.*;

class UsersControllerTests {

    // Create an app without starting a server manually
    Javalin app = Javalin.create(config -> {
        config.routes.apiBuilder(() -> {
            crud("users/{id}", new UsersController());
        });
    });

    @Test
    void get_users_returns_200() {

        JavalinTest.test(app, (server, client) -> {

            var response = client.get("/users");

            assertEquals(200, response.code());

        });
    }
}

