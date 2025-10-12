package com.khdour.controllers;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.inject.Inject;
import com.khdour.services.AccountService;
import com.khdour.services.CommentService;
import com.khdour.services.TweetImageService;
import com.khdour.services.TweetLikeService;
import com.khdour.services.TweetMediaService;
import com.khdour.services.TweetService;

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

        controllerMethod controller = new controllerMethod(tweetService, commentService, accountService, tweetMediaService, tweetLikeService, tweetImageService);
        app.get("/", controller::redirectToLogin);

        app.get("/tweets", controller::getTweets);

        app.get("/tweet/loadTweet", controller::loadTweetPage);

        app.get("/user/{username}", controller::getUserProfile);

        // app.before("/user/{username}/image", ctx -> {
        // Account currentUser = ctx.sessionAttribute("currentUser");
        // String userParam = ctx.pathParam("username");
        // if (currentUser == null || !currentUser.getUsername().equals(userParam)) {
        // ctx.status(403).html("You are not authorized to change this profile image.");
        // return;
        // }
        // UploadedFile file = ctx.uploadedFile("userProfileImage");
        // if (file != null) {
        // FileUtil.streamToFile(file.content(),
        // "twitter/src/main/resources/webapp/img/" + file.filename());
        // }

        // });

        app.patch("/user/{username}/image", controller::updateUserImage);

        app.get("/user/{username}/updatePassword", controller::getUpdatePasswordForm);

        app.get("/user/{username}/updateProfile", controller::getUpdateProfileForm);

        app.put("/user/{username}/updatePassword", controller::updatePassword);

        app.put("/user/{username}/updateProfile", controller::updateProfile);

        app.get("/tweet/update/{id}", controller::getUpdateTweetForm);

        app.post("/tweet/update/{id}", controller::updateTweet);

        app.get("/tweet/cancelUpdate/{id}", controller::cancelTweetUpdate);

        app.delete("/tweet/{id}", controller::deleteTweet);

        app.post("/tweet/{id}/like", controller::likeTweet);

        app.get("/searchAccount", controller::searchAccount);

        app.post("/login", controller::loginUser);

        app.post("/signup", controller::signupUser);

        app.post("/uploads", controller::uploadFiles);

        app.post("/newTweet", controller::createNewTweet);

        app.get("/tweet/retweetPreview/{id}", controller::getRetweetPreview);

        app.post("/tweet/retweet/{id}", controller::createRetweet);

        app.post("/tweet/retweetCount/{id}", controller::getRetweetCount);

        app.get("/tweet/replyPreview/{id}", controller::getReplyPreview);

        app.post("/tweet/reply/{id}", controller::createReply);

        app.get("/tweet/showComments", controller::showComments);

        app.start(8080);
    }
}
