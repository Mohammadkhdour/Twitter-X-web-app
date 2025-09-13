package com.khdour;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.inject.Inject;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class twitterController {
    private AccountService accountService;

    @Inject
    public twitterController(AccountService accountService) {
        this.accountService = accountService;
    }

    public void registerRoutes() {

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

        app.get("/searchAccount", ctx -> {
    String query = ctx.queryParam("username");

    List<Account> accounts = accountService.searchAccounts(query != null ? query : "");
    // Thread.sleep(2000); // Simulate loading delay
    accounts.forEach(acc -> System.out.println("here is account"+acc.toString()));
    Map<String, Object> context = new HashMap<>();
    context.put("accounts", accounts);

    pebbleController pebble = new pebbleController("templates/pebble/searchResults.peb");
    String output = pebble.render(context);
    ctx.status(200);
    ctx.html(output);
});

        app.start(8090);
    }
}
