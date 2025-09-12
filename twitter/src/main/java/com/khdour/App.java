package com.khdour;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.google.inject.Guice;
import com.google.inject.Injector;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        Injector injector = Guice.createInjector(new twitterModule());
        flywayMigration migration = injector.getInstance(flywayMigration.class);
        migration.migrateDatabase();

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/webapp", Location.CLASSPATH);
        });

        app.get("/", ctx -> {
            ctx.redirect("/home.html");
            // Map<String, Object> context = new HashMap<>();
            // pebbleController pebble = new pebbleController("templates/pebble/test.peb");
            // String output = pebble.render(context);
            // ctx.status(200);
            // ctx.html(output);
        });

        app.get("/tweets", ctx -> {
            // Get page parameter, default to 1
            String pageParam = ctx.queryParam("page");
            int page = pageParam != null ? Integer.parseInt(pageParam) : 1;
            
            // Simulate loading delay to see spinner
            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            Map<String, Object> context = new HashMap<>();
            context.put("page", page);
            
            pebbleController pebble = new pebbleController("templates/pebble/tweet.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.get("/users/username", ctx ->{
            Map<String, Object> context = new HashMap<>();
            context.put("username", "username");

            pebbleController pebble = new pebbleController("templates/pebble/userProfile.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });
        app.start(8090);
    }
}
