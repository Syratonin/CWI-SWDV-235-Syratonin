package edu.cwi;

import edu.cwi.TransactionController;
import io.javalin.Javalin;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.http.staticfiles.Location;
import static io.javalin.apibuilder.ApiBuilder.*;

import java.util.List;

import io.javalin.rendering.template.JavalinJte;

public class Main {
    public static void main(String[] args) {
        var app = Javalin.create(config -> {

            config.fileRenderer(new JavalinJte());

            config.routes.beforeMatched(ctx -> {

                if (ctx.routeRoles().isEmpty()) {
                    return;
                }

                String role = ctx.cookieStore().get("user-role");

                if (role == null) {
                    throw new UnauthorizedResponse();
                }

                AppRole appRole = AppRole.valueOf(role);

                if (!ctx.routeRoles().contains(appRole)) {
                    throw new UnauthorizedResponse();
                }
            });

            config.staticFiles.add("/public", Location.CLASSPATH);

            config.routes.apiBuilder(() -> {

                get("/", ctx -> ctx.render("jte/loginPage.jte"));

                post("/login", AuthController::authenticate);

                post("/logout", AuthController::logout);

                path("/", List.of(AppRole.CUSTOMER), () -> {

                    get("/accounts", AuthController::renderAccounts);

                    get("/account/{id}", AuthController::renderAccountDetail);
                });

                crud("transactions/{id}", new TransactionController());

                crud("users/{id}", new UsersController());

            });
        });
        app.start(7070);
    }
}
