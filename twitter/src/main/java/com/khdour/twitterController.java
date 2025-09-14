package com.khdour;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.inject.Inject;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class twitterController {
    private AccountService accountService;
    private TweetService tweetService;

    @Inject
    public twitterController(AccountService accountService, TweetService tweetService) {
        this.accountService = accountService;
        this.tweetService = tweetService;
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


            Thread.sleep(1000); // 1 second delay
            Map<String, Object> context = new HashMap<>();
            context.put("page", page);
            context.put("tweets", tweetService.getAllTweets());

            pebbleController pebble = new pebbleController("templates/pebble/tweet.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.get("/users/username", ctx -> {
            String userParam = ctx.queryParam("name");
            Map<String, Object> context = new HashMap<>();
            context.put("username", userParam);
            context.put("tweets", tweetService.getTweetsByUserId(accountService.getAccountByUsername(userParam).getAid()));

            pebbleController pebble = new pebbleController("templates/pebble/userProfile.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.get("/searchAccount", ctx -> {
            String query = ctx.queryParam("username");

            List<Account> accounts = accountService.searchAccounts(query != null ? query : "");
            accounts.forEach(acc -> System.out.println("here is account" + acc.toString()));
            Map<String, Object> context = new HashMap<>();
            context.put("accounts", accounts);

            pebbleController pebble = new pebbleController("templates/pebble/searchResults.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

              // get posts
        app.get("/posts", ctx -> {
            Map<String, Object> context = new HashMap<>();
            // Tweet tweet  = new Tweet(1,3, "Hello World", "2023-10-10");
            // tweetService.createTweet(tweet);
            context.put("username", tweetService.getUsernameById(3));

            pebbleController pebble = new pebbleController("templates/pebble/post.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });


        app.start(8080);
    }
}
