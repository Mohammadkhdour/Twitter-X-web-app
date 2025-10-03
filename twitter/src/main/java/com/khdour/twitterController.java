package com.khdour;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.checkerframework.checker.units.qual.C;

import com.google.inject.Inject;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.UploadedFile;
import io.javalin.http.staticfiles.Location;
import io.javalin.util.FileUtil;

public class twitterController {
    private AccountService accountService;
    private TweetService tweetService;
    private TweetMediaService tweetMediaService;
    private TweetImageService tweetImageService;
    private TweetLikeService tweetLikeService;
    private CommentService commentService;

    @Inject
    public twitterController(AccountService accountService, TweetService tweetService,
            TweetMediaService tweetMediaService, TweetImageService tweetImageService,
            TweetLikeService tweetLikeService, CommentService commentService) {
        this.accountService = accountService;
        this.tweetService = tweetService;
        this.tweetMediaService = tweetMediaService;
        this.tweetImageService = tweetImageService;
        this.tweetLikeService = tweetLikeService;
        this.commentService = commentService;
    }

    public void registerRoutes() {

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/webapp", Location.CLASSPATH);
        });

        app.get("/", ctx -> {
            ctx.redirect("/login_signup.html");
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
            if (tweetService.getTweetsPage(page).isEmpty()) {
                // ctx.status(205);
                ctx.html("No more tweets");
                return;
            }
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to view tweets.");
                return;
            }

            Thread.sleep(1000); // 1 second delay
            Map<String, Object> context = new HashMap<>();
            context.put("page", page);
            pebbleController pebble = new pebbleController("templates/pebble/tweets.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.get("/tweet/loadTweet", ctx -> {
            String pageParam = ctx.queryParam("page");
            // int page = Integer.parseInt(ctx.queryParam("page"));
            Account currentUser = ctx.sessionAttribute("currentUser");
             Map<String, Object> context = new HashMap<>();
            List<DtoTweet> dtoTweets = new ArrayList<>();
            List<Tweet> tweets =  (pageParam != null) ? tweetService.getTweetsPage(Integer.parseInt(pageParam)) : (ctx.queryParam("Profile") != null) ? tweetService.getTweetsByUsername(ctx.queryParam("Profile")) : new ArrayList<>();
            for (Tweet tweet : tweets) {
                String username = tweetService.getUsernameForTweet(tweet.getTid());
                if (tweet.getReTweetId() == null) {
                    DtoTweetResponse dtoTweetResponse = new DtoTweetResponse(
                        tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweet.getTid()),
                        tweetLikeService.likeCount(tweet.getTid()),
                        commentService.commentCount(tweet.getTid()),
                        tweetService.retweetCount(tweet.getTid())
                    );
                    DtoTweet dtoTweet = new DtoTweet(tweet, tweetMediaService.getTweetMediaByTweetId(tweet.getTid()),
                            accountService.getAccountByUsername(username), null, dtoTweetResponse, currentUser);
                    dtoTweets.add(dtoTweet);
                    continue;
                }
                DtoTweetResponse dtoRetweetLike = new DtoTweetResponse(
                    tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweet.getReTweetId()),
                    tweetLikeService.likeCount(tweet.getReTweetId()),
                    commentService.commentCount(tweet.getReTweetId()),
                    tweetService.retweetCount(tweet.getReTweetId())
                );
                DtoTweet reTweeted = new DtoTweet(tweetService.getTweetById(tweet.getReTweetId()),
                        tweetMediaService.getTweetMediaByTweetId(tweet.getReTweetId()),
                        accountService.getAccountByTweetId(tweet.getReTweetId()), null, dtoRetweetLike, currentUser);
                DtoTweetResponse dtoTweetResponse = new DtoTweetResponse(
                    tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweet.getTid()),
                    tweetLikeService.likeCount(tweet.getTid()),
                    commentService.commentCount(tweet.getTid()),
                    tweetService.retweetCount(tweet.getTid())
                );
                DtoTweet dtoTweet = new DtoTweet(tweet, tweetMediaService.getTweetMediaByTweetId(tweet.getTid()),
                        accountService.getAccountByUsername(username), reTweeted, dtoTweetResponse, currentUser);
                dtoTweets.add(dtoTweet);
            }
            context.put("tweets", dtoTweets);
            pebbleController pebble = new pebbleController("templates/pebble/loadPage.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.get("/user/{username}", ctx -> {
            String userParam = ctx.pathParam("username");
            String name;
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (userParam.equals("myProfile")) {
                if (ctx.sessionAttribute("currentUser") != null) {
                    name = currentUser.getUsername();
                } else {
                    ctx.status(400);
                    ctx.result("User not found");
                    return;
                }
            } else {
                name = userParam;
            }
            Map<String, Object> context = new HashMap<>();

            List<DtoTweet> dtoTweets = new ArrayList<>();
            for (Tweet tweet : tweetService.getTweetsByUsername(name)) {
                if (tweet.getReTweetId() == null) {
                    DtoTweetResponse dtoTweetResponse = new DtoTweetResponse(
                        tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweet.getTid()),
                        tweetLikeService.likeCount(tweet.getTid()),
                        commentService.commentCount(tweet.getTid()),
                        tweetService.retweetCount(tweet.getTid())
                    );
                    DtoTweet dtoTweet = new DtoTweet(tweet, tweetMediaService.getTweetMediaByTweetId(tweet.getTid()),
                            accountService.getAccountByUsername(name), null, dtoTweetResponse, currentUser);
                    dtoTweets.add(dtoTweet);
                    continue;
                }
                DtoTweetResponse dtoReTweetedLike = new DtoTweetResponse(
                    tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweet.getReTweetId()),
                    tweetLikeService.likeCount(tweet.getReTweetId()),
                    commentService.commentCount(tweet.getReTweetId()),
                    tweetService.retweetCount(tweet.getReTweetId())
                );
                DtoTweet reTweeted = new DtoTweet(tweetService.getTweetById(tweet.getReTweetId()),
                        tweetMediaService.getTweetMediaByTweetId(tweet.getReTweetId()),
                        accountService.getAccountByTweetId(tweet.getReTweetId()), null, dtoReTweetedLike, currentUser);
                DtoTweet dtoTweet = new DtoTweet(tweet, tweetMediaService.getTweetMediaByTweetId(tweet.getTid()),
                        accountService.getAccountByUsername(name), reTweeted, new DtoTweetResponse(
                            tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweet.getTid()),
                            tweetLikeService.likeCount(tweet.getTid()),
                            commentService.commentCount(tweet.getTid()),
                            tweetService.retweetCount(tweet.getTid())
                        ), currentUser);
                dtoTweets.add(dtoTweet);
            }
            context.put("username", name);
            context.put("tweets", dtoTweets);
            context.put("bio", accountService.getAccountByUsername(name).getBio());
            context.put("userImage_url", accountService.getAccountByUsername(name).getUserImage_url());
            context.put("currentUser", currentUser);
            pebbleController pebble = new pebbleController("templates/pebble/userProfile.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        // app.before("/user/{username}/image", ctx -> {
        //     Account currentUser = ctx.sessionAttribute("currentUser");
        //     String userParam = ctx.pathParam("username");
        //     if (currentUser == null || !currentUser.getUsername().equals(userParam)) {
        //         ctx.status(403).html("You are not authorized to change this profile image.");
        //         return;
        //     }
        //     UploadedFile file = ctx.uploadedFile("userProfileImage");
        //     if (file != null) {
        //         FileUtil.streamToFile(file.content(),
        //                 "twitter/src/main/resources/webapp/img/" + file.filename());
        //     }

        // });

        app.patch("/user/{username}/image", ctx -> {
            UploadedFile file = ctx.uploadedFile("userProfileImageInput"); 
            Account currentUser = ctx.sessionAttribute("currentUser");
            String username = ctx.pathParam("username");
            if (currentUser == null || !currentUser.getUsername().equals(username)) {
                ctx.status(403).html("You are not authorized to change this profile image.");
                return;
            }
            if (file != null) {
                FileUtil.streamToFile(file.content(),
                        "twitter/src/main/resources/webapp/img/" + file.filename());
            }
            accountService.updateUserImage(currentUser.getAid(), "/img/" + file.filename());
            currentUser.setUserImage_url("/img/" + file.filename());
            ctx.sessionAttribute("currentUser", currentUser);
            Map<String, Object> context = new HashMap<>();
            context.put("userImage_url", accountService.getAccountByUsername(currentUser.getUsername()).getUserImage_url());
            context.put("username", username);
            context.put("bio", accountService.getAccountByUsername(currentUser.getUsername()).getBio());
            context.put("currentUser", currentUser);
            pebbleController pebble = new pebbleController("templates/pebble/userProfile.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.get("/user/{username}/updatePassword", ctx -> {
            Account currentUser = ctx.sessionAttribute("currentUser");
            String username = ctx.pathParam("username");
            if (currentUser == null || !currentUser.getUsername().equals(username)) {
                ctx.status(403).html("You are not authorized to change this password.");
                return;
            }
            Map<String, Object> context = new HashMap<>();
            context.put("currentUser", currentUser);
            pebbleController pebble = new pebbleController("templates/pebble/updatePassword.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.get("/user/{username}/updateProfile", ctx -> {
            Account currentUser = ctx.sessionAttribute("currentUser");
            String username = ctx.pathParam("username");

            if (currentUser == null || !currentUser.getUsername().equals(username)) {
                ctx.status(403).html("You are not authorized to change these credentials.");
                return;
            }
            Map<String, Object> context = new HashMap<>();
            context.put("currentUser", currentUser);
            pebbleController pebble = new pebbleController("templates/pebble/updateProfile.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.put("/user/{username}/updatePassword", ctx -> {
            Account currentUser = ctx.sessionAttribute("currentUser");
            String username = ctx.pathParam("username");
            if (currentUser == null || !currentUser.getUsername().equals(username)) {
                ctx.status(403).html("You are not authorized to change these credentials.");
                return;
            }
            String currentPassword = ctx.formParam("currentPassword");
            String newPassword = ctx.formParam("password");
            String confirmPassword = ctx.formParam("confirmPassword");
            Map<String, Object> context = new HashMap<>();
            pebbleController pebble = new pebbleController("templates/pebble/updatePassword.peb");
            context.put("currentUser", currentUser);
            context.put("isValidCurrent", "is-valid");
            context.put("currentPassword", currentPassword);

            if ( newPassword.isEmpty() || confirmPassword.isEmpty() || currentPassword.isEmpty() ) {
                ctx.status(400).html("All fields are required.");
                return;
            }
            if (!currentUser.getPassword().equals(currentPassword)) {
                context.put("isValidCurrent", "is-invalid");
                String output = pebble.render(context);
                ctx.html(output);
                return;
            }

            context.put("isValidNew", "is-valid");

            if (!newPassword.equals(confirmPassword)) {
                context.put("isValidNew", "is-invalid");
                String output = pebble.render(context);
                ctx.html(output);
                return;
            }

            accountService.updateAccount(currentUser.getAid(), currentUser.getUsername(), newPassword,
                    currentUser.getEmail());
            Account updatedUser = accountService.getAccountByUsername(currentUser.getUsername());
            ctx.sessionAttribute("currentUser", updatedUser);
            context.put("currentUser", updatedUser);
            context.put("userImage_url", updatedUser.getUserImage_url());
            context.put("username", currentUser.getUsername());
            pebbleController pebble2 = new pebbleController("templates/pebble/userProfile.peb");
            String output = pebble2.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.put("/user/{username}/updateProfile", ctx -> {
            Account currentUser = ctx.sessionAttribute("currentUser");
            String username = ctx.pathParam("username");
            String newBio = ctx.formParam("bio");
            String newEmail = ctx.formParam("email");
            String newUsername = ctx.formParam("username");

            if (currentUser == null || !currentUser.getUsername().equals(username)) {
                ctx.status(403).html("You are not authorized to change these credentials.");
                return;
            }
            if (newUsername == null || newUsername.isEmpty() || newEmail == null || newEmail.isEmpty()) {
                ctx.status(400).html("All fields are required.");
                return;
            }
            if (!newUsername.equals(currentUser.getUsername())
                    && accountService.getAccountByUsername(newUsername) != null) {
                ctx.status(400).html("Username already exists.");
                return;
            }
            if (!newEmail.equals(currentUser.getEmail())
                    && accountService.getAccountByEmail(newEmail) != null) {
                ctx.status(400).html("Email already exists.");
                return;
            }
            currentUser.setUsername(newUsername);
            currentUser.setEmail(newEmail);
            currentUser.setBio(newBio);
            
            accountService.updateAccount(currentUser);
            ctx.sessionAttribute("currentUser", currentUser);
            Map<String, Object> context = new HashMap<>();
            context.put("currentUser", currentUser);
            context.put("userImage_url", currentUser.getUserImage_url());
            context.put("username", currentUser.getUsername());
            context.put("bio", currentUser.getBio());
            pebbleController pebble = new pebbleController("templates/pebble/userProfile.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.get("/tweet/update/{id}", ctx -> {
            int tweetId = Integer.parseInt(ctx.pathParam("id"));
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to update a tweet.");
                return;
            }
            Tweet tweet = tweetService.getTweetById(tweetId);
            if (tweet == null) {
                ctx.status(404).html("Tweet not found.");
                return;
            }
            if (tweet.getAid() != currentUser.getAid()) {
                ctx.status(403).html("You are not authorized to update this tweet.");
                return;
            }
            Map<String, Object> context = new HashMap<>();
            DtoTweetResponse dtoTweetResponse = new DtoTweetResponse(
                tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweet.getTid()),
                tweetLikeService.likeCount(tweet.getTid()),
                commentService.commentCount(tweet.getTid()),
                tweetService.retweetCount(tweet.getTid())
            );
            DtoTweet dtoTweet = new DtoTweet(tweet, tweetMediaService.getTweetMediaByTweetId(tweet.getTid()),
                    accountService.getAccountByUsername(currentUser.getUsername()), null, dtoTweetResponse, currentUser);
            context.put("dtoTweet", dtoTweet);
            pebbleController pebble = new pebbleController("templates/pebble/updateTweet.peb");
            String output = pebble.render(context);
            ctx.status(200);
            ctx.html(output);
        });

        app.post("/tweet/update/{id}", ctx -> {
            int tweetId = Integer.parseInt(ctx.pathParam("id"));
            String newContent = ctx.formParam("content");
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to update a tweet.");
                return;
            }
            Tweet tweet = tweetService.getTweetById(tweetId);
            if (tweet == null) {
                ctx.status(404).html("Tweet not found.");
                return;
            }
            if (tweet.getAid() != currentUser.getAid()) {
                ctx.status(403).html("You are not authorized to update this tweet.");
                return;
            }
            if (newContent == null || newContent.isEmpty() || newContent.length() > 280) {
                ctx.status(400).html("Content must be between 1 and 280 characters.");
                return;
            }
            tweetService.updateTweetContent(tweetId, newContent);            
            ctx.status(200);
            ctx.html(newContent);
        });

        app.get("/tweet/cancelUpdate/{id}", ctx -> {
            int tweetId = Integer.parseInt(ctx.pathParam("id"));
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to update a tweet.");
                return;
            }
            Tweet tweet = tweetService.getTweetById(tweetId);
            if (tweet == null) {
                ctx.status(404).html("Tweet not found.");
                return;
            }
            if (tweet.getAid() != currentUser.getAid()) {
                ctx.status(403).html("You are not authorized to update this tweet.");
                return;
            }
            ctx.status(200);
            ctx.html(tweet.getContent());
        });

        app.delete("/tweet/{id}", ctx -> {
            int tweetId = Integer.parseInt(ctx.pathParam("id"));
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to delete a tweet.");
                return;
            }
            Tweet tweet = tweetService.getTweetById(tweetId);
            if (tweet == null) {
                ctx.status(404).html("Tweet not found.");
                return;
            }
            if (tweet.getAid() != currentUser.getAid()) {
                ctx.status(403).html("You are not authorized to delete this tweet.");
                return;
            }
            tweetService.deleteTweet(tweetId);
            ctx.status(200);
        });

        app.post("/tweet/{id}/like", ctx -> {
            int tweetId = Integer.parseInt(ctx.pathParam("id"));
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to like a tweet.");
                return;
            }
            Tweet tweet = tweetService.getTweetById(tweetId);
            if (tweet == null) {
                ctx.status(404).html("Tweet not found.");
                return;
            }
            if (tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweetId)) {
                int likeCount = tweetLikeService.likeCount(tweetId);
                likeCount--;
                tweetLikeService.deleteLike(currentUser.getAid(), tweetId);
                ctx.status(200).html(""+likeCount);
                return;
            }
            else{
            int likeCount = tweetLikeService.likeCount(tweetId);
            likeCount++;
            tweetLikeService.createLike(currentUser.getAid(), tweetId);
            ctx.status(200).html(""+likeCount);
            return;
            }
            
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

        app.post("/login", this::loginUser);

        app.post("/signup", ctx -> {
            String username = ctx.formParam("username");
            String password = ctx.formParam("password");
            String email = ctx.formParam("email");

            if (accountService.getAccountByUsername(username) != null || accountService.getAccountByEmail(email) != null) {
                ctx.status(400).html("Username or email already exists");
                return;
            }

            Account newAccount = new Account(username, password, email, null);
            accountService.createAccount(newAccount);
            ctx.sessionAttribute("currentUser", newAccount);
            ctx.redirect("/home.html");
        });

        app.post("/uploads", ctx -> {
            Map<String, Object> context = new HashMap<>();
            List<Map<String, String>> files = new ArrayList<>();
            ctx.uploadedFiles("media").forEach(uploadedFile -> {
                FileUtil.streamToFile(uploadedFile.content(),
                        "twitter/src/main/resources/webapp/img/" + uploadedFile.filename());
                System.out.println(uploadedFile.filename());
                Map<String, String> fileInfo = new HashMap<>();
                fileInfo.put("name", uploadedFile.filename());
                if( uploadedFile.contentType().startsWith("video/") ) {
                    fileInfo.put("type", "video");
                } else if( uploadedFile.contentType().startsWith("audio/") ) {
                    fileInfo.put("type", "audio");
                } else {
                    fileInfo.put("type", "image");
                }
                files.add(fileInfo);
            });
            context.put("files", files);
            pebbleController template = new pebbleController("templates/pebble/mediaPreview.peb");
            String output = template.render(context);
            ctx.html(output);

            // ctx.html("Files uploaded successfully");

            // Map<String, Object> context = new HashMap<>();
            // ctx.uploadedFiles("media").forEach(uploadedFile -> {
            // if( uploadedFile != null ) {
            // try (InputStream fileContent = uploadedFile.content()) {
            // byte[] data = fileContent.readAllBytes();
            // String name = uploadedFile.filename();
            // TweetImage tweetImage = new TweetImage();
            // tweetImage.setMedia(data);
            // tweetImage.setName(name);
            // tweetImage.setTid(1); // Set the Tid as needed
            // tweetImageService.uploadImage(tweetImage);
            //
            // } catch (IOException e) {
            // e.printStackTrace();
            // }
            // }
            // System.out.println("filename: " + uploadedFile.filename());
            // });
            // ctx.html("Files uploaded successfully");
            // TweetImage image = tweetImageService.getImage(1);
            // context.put("media",image);
            // pebbleController template = new
            // pebbleController("templates/pebble/mediaPreview.peb");
            // String output = template.render(context);
            // ctx.result(image.getMedia());

        });

        app.post("/newTweet", ctx -> {
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to post a tweet.");
                return;
            }

            String content = ctx.formParam("content");

            if (content == null || content.trim().isEmpty()) {
                ctx.status(400).html("Tweet content cannot be empty.");
                return;
            }

            // System.out.println("this is file path:" + filePath);

            Tweet newTweet = new Tweet();
            newTweet.setAid(currentUser.getAid());
            newTweet.setContent(content);
            newTweet.setCreated_at(ZonedDateTime.now());
            tweetService.createTweet(newTweet);

            List<TweetMedia> tweetMedias = new ArrayList<>();

            ctx.uploadedFiles("media").forEach(uploadedFile -> {
                System.out.println("filename: " + uploadedFile.filename());
                TweetMedia tweetMedia = new TweetMedia();
                String type = uploadedFile.contentType();
                if (type.startsWith("video/")) {
                    tweetMedia.setMedia_type(TweetMedia.MediaType.VIDEO);
                } else if (type.startsWith("audio/")) {
                    tweetMedia.setMedia_type(TweetMedia.MediaType.AUDIO);
                } else if(type.startsWith("image/")) {
                    tweetMedia.setMedia_type(TweetMedia.MediaType.IMAGE);
                }
                tweetMedia.setMedia_url("/img/" + uploadedFile.filename());
                tweetMedia.setTid(newTweet.getTid()); // Set after tweet is created
                tweetMedias.add(tweetMedia);
                tweetMediaService.createTweetMedia(tweetMedia);

            });
            Map<String, Object> context = new HashMap<>();
            DtoTweet dtoTweet = new DtoTweet(newTweet, tweetMedias, currentUser, null, new DtoTweetResponse(), currentUser);
            context.put("DtoTweet", dtoTweet);
            pebbleController template = new pebbleController("templates/pebble/newPost.peb");
            ctx.status(201).html(template.render(context));
        });

        app.get("/tweet/retweetPreview/{id}", ctx -> {
            int tweetId = Integer.parseInt(ctx.pathParam("id"));
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to post a tweet.");
                return;
            }
            Map<String, Object> context = new HashMap<>();
            DtoTweetResponse dtoTweetResponse = new DtoTweetResponse(
                tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweetId),
                tweetLikeService.likeCount(tweetId),
                commentService.commentCount(tweetId),
                tweetService.retweetCount(tweetId)
            );
            DtoTweet dtoTweet = new DtoTweet(tweetService.getTweetById(tweetId),
                    tweetMediaService.getTweetMediaByTweetId(tweetId), accountService.getAccountByTweetId(tweetId),
                    null, dtoTweetResponse, currentUser);
            context.put("dtoTweet", dtoTweet);
            context.put("currentUser", currentUser);
            pebbleController template = new pebbleController("templates/pebble/retweetPreview.peb");
            ctx.status(200).html(template.render(context));
        });

        app.post("/tweet/retweet/{id}", ctx -> {
            Account currentUser = ctx.sessionAttribute("currentUser");
            int reTweetId = Integer.parseInt(ctx.pathParam("id"));
            

            if (currentUser == null) {
                ctx.status(401).html("Please log in to post a tweet.");
                return;
            }

            String content = ctx.formParam("retweetComment");

            if (content == null || content.trim().isEmpty()) {
                ctx.status(400).html("Tweet content cannot be empty.");
                return;
            }

            // System.out.println("this is file path:" + filePath);

            Tweet newTweet = new Tweet();
            newTweet.setAid(currentUser.getAid());
            newTweet.setContent(content);
            newTweet.setCreated_at(ZonedDateTime.now());
            newTweet.setReTweetId(reTweetId);
            tweetService.createTweet(newTweet);

            Map<String, Object> context = new HashMap<>();
            DtoTweetResponse dtoRetweetLike = new DtoTweetResponse(tweetLikeService.hasUserLikedTweet(reTweetId, currentUser.getAid()), tweetLikeService.likeCount(reTweetId), commentService.commentCount(reTweetId), tweetService.retweetCount(reTweetId));
            DtoTweet dtoRetweet = new DtoTweet(tweetService.getTweetById(reTweetId),
                    tweetMediaService.getTweetMediaByTweetId(reTweetId), accountService.getAccountByTweetId(reTweetId),
                    null, dtoRetweetLike, currentUser);
            DtoTweet dtoTweet = new DtoTweet(newTweet, null, currentUser, dtoRetweet, new DtoTweetResponse(), currentUser);
            context.put("DtoTweet", dtoTweet);
            pebbleController template = new pebbleController("templates/pebble/newPost.peb");
            ctx.status(201).html(template.render(context));

        });

        app.post("/tweet/retweetCount/{id}", ctx -> {
            int tweetId = Integer.parseInt(ctx.pathParam("id"));
            int retweetCount = tweetService.retweetCount(tweetId);
            retweetCount++;
            ctx.status(201).html(""+retweetCount);
        });

        app.get("/tweet/replyPreview/{id}", ctx -> {
            int tweetId = Integer.parseInt(ctx.pathParam("id"));
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to post a tweet.");
                return;
            }
            Map<String, Object> context = new HashMap<>();
            DtoTweetResponse dtoTweetResponse = new DtoTweetResponse(
                tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweetId),
                tweetLikeService.likeCount(tweetId),
                commentService.commentCount(tweetId),
                tweetService.retweetCount(tweetId)
            );
            DtoTweet dtoTweet = new DtoTweet(tweetService.getTweetById(tweetId),
                    tweetMediaService.getTweetMediaByTweetId(tweetId), accountService.getAccountByTweetId(tweetId),
                    null, dtoTweetResponse, currentUser);
            context.put("dtoTweet", dtoTweet);
            context.put("currentUser", currentUser);
            context.put("comments", commentService.getCommentsByTweetId(tweetId));
            pebbleController template = new pebbleController("templates/pebble/commentPreview.peb");
            ctx.status(200).html(template.render(context));
        });

        app.post("/tweet/reply/{id}", ctx -> {
            Account currentUser = ctx.sessionAttribute("currentUser");
            int tweetId = Integer.parseInt(ctx.pathParam("id"));

            if (currentUser == null) {
                ctx.status(401).html("Please log in to post a tweet.");
                return;
            }

            String content = ctx.formParam("Comment");

            if (content == null || content.trim().isEmpty()) {
                ctx.status(400).html("Comment content cannot be empty.");
                return;
            }

            Comment newComment = new Comment();
            newComment.setAid(currentUser.getAid());
            newComment.setTid(tweetId);
            newComment.setContent(content);
            newComment.setCreated_at(ZonedDateTime.now());
            commentService.createComment(newComment);
            int commentCount = commentService.commentCount(tweetId);
            ctx.status(201).html(""+commentCount);
            return;

            // Map<String, Object> context = new HashMap<>();
            // dtoTweetResponse dtoTweetResponse = new dtoTweetResponse(
            //     tweetLikeService.likeCount(tweetId),
            //     tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweetId)
            // );
            // DtoTweet dtoTweet = new DtoTweet(tweetService.getTweetById(tweetId),
            //         tweetMediaService.getTweetMediaByTweetId(tweetId), accountService.getAccountByTweetId(tweetId),
            //         null, dtoTweetResponse);
            // context.put("dtoTweet", dtoTweet);
            // context.put("currentUser", currentUser);
            // context.put("comments", commentService.getCommentsByTweetId(tweetId));
            // pebbleController template = new pebbleController("templates/pebble/commentView.peb");
            // ctx.status(201).html(template.render(context));


        });

        app.get("/tweet/showComments", ctx -> {
            int tweetId = Integer.parseInt(ctx.queryParam("tweetId"));
            Account currentUser = ctx.sessionAttribute("currentUser");
            if (currentUser == null) {
                ctx.status(401).html("Please log in to post a tweet.");
                return;
            }
            Map<String, Object> context = new HashMap<>();
            DtoTweetResponse dtoTweetResponse = new DtoTweetResponse(
                tweetLikeService.hasUserLikedTweet(currentUser.getAid(), tweetId),
                tweetLikeService.likeCount(tweetId),
                commentService.commentCount(tweetId),
                tweetService.retweetCount(tweetId)
            );
            Tweet tweet = tweetService.getTweetById(tweetId);
            DtoTweet dtoRtweet = null;
            if( tweet.getReTweetId() != null) {
            dtoRtweet = new DtoTweet(tweetService.getTweetById(tweet.getReTweetId()),
                    tweetMediaService.getTweetMediaByTweetId(tweet.getReTweetId()), accountService.getAccountByTweetId(tweet.getReTweetId()),
                    null, null, currentUser);
            }
            DtoTweet dtoTweet = new DtoTweet(tweetService.getTweetById(tweetId),
                    tweetMediaService.getTweetMediaByTweetId(tweetId), accountService.getAccountByTweetId(tweetId),
                    dtoRtweet, dtoTweetResponse, currentUser);

           // DtoTweet dtoComments = new DtoTweet();
           List<DtoComment> dtoComments = new ArrayList<>();
           for( Comment comment : commentService.getCommentsByTweetId(tweetId)) {
            DtoComment dtoComment = new DtoComment(comment, accountService.getAccount(comment.getAid()),null,null,null);
            dtoComments.add(dtoComment);
           }
        //    List<DtoReply> dtoReplies = new ArrayList<>();
        //    for( DtoComment dtoComment : dtoComments) {
        //     for( Comment reply : commentService.getRepliesByCommentId(dtoComment.getComment().getCid())) {
        //         DtoReply dtoReply = new DtoReply(reply, accountService.getAccount(reply.getAid()), null, null, null);
        //         dtoReplies.add(dtoReply);
        //     }
        //    }
            context.put("dtoTweet", dtoTweet);
            context.put("currentUser", currentUser);
            context.put("comments", dtoComments);
            pebbleController template = new pebbleController("templates/pebble/commentView.peb");
            ctx.status(200).html(template.render(context));

        });

        app.start(8080);
    }

    public void loginUser(Context ctx) {
            String usernameOrEmail = ctx.formParam("username");
            String password = ctx.formParam("password");

            Account accountByUsername = accountService.getAccountByUsername(usernameOrEmail);
            Account accountByEmail = accountService.getAccountByEmail(usernameOrEmail);
            Map <String, Object> context = new HashMap<>();

            if ((accountByUsername != null && accountByUsername.getPassword().equals(password))
                    || (accountByEmail != null && accountByEmail.getPassword().equals(password))) {
                ctx.sessionAttribute("currentUser", accountByUsername != null ? accountByUsername : accountByEmail);
                ctx.header("HX-Redirect", "/home.html");
                ctx.status(200);
                return;
                
            } else if(usernameOrEmail == null && password == null) {
                pebbleController pebble = new pebbleController("templates/pebble/loginForm.peb");
                String output = pebble.render(context);
                ctx.html(output);
            }
            else {
               
                context.put("validusername","is-invalid");
                context.put("validpassword","is-invalid");
                pebbleController pebble = new pebbleController("templates/pebble/loginForm.peb");
                String output = pebble.render(context);
                ctx.html(output);
            }
        }
}
