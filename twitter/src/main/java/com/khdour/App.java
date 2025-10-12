package com.khdour;

import java.time.ZonedDateTime;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.khdour.config.flywayMigration;
import com.khdour.config.twitterModule;
import com.khdour.controllers.twitterController;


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

    //     AccountService accountService = injector.getInstance(AccountService.class);
    //      accountService.createAccount(new Account( "user1", "pass1", "user1@example.com", ZonedDateTime.now()));
    //      accountService.createAccount(new Account( "user2", "pass2", "user2@example.com", ZonedDateTime.now()));
    //      accountService.createAccount(new Account( "user3", "pass3", "user3@example.com", ZonedDateTime.now()));
        
    //      TweetService tweetService = injector.getInstance(TweetService.class);
    //      tweetService.createTweet(new Tweet(2, 1, "Hello World", ZonedDateTime.now(),null));
    //      tweetService.createTweet(new Tweet(3, 2, "Another Tweet", ZonedDateTime.now(),null));
    //      tweetService.createTweet(new Tweet(4, 3, "Yet Another Tweet", ZonedDateTime.now(),1));
    //      tweetService.createTweet(new Tweet(5, 1, "More Tweets", ZonedDateTime.now(),null));
    //      tweetService.createTweet(new Tweet(6, 2, "Tweet Tweet", ZonedDateTime.now(),3));
    //      tweetService.createTweet(new Tweet(7, 3, "Last Tweet", ZonedDateTime.now(),null));


    //    TweetLikeService likeService = injector.getInstance(TweetLikeService.class);
    //     likeService.createLike(new TweetLike(1,1,2));
    //     likeService.createLike(new TweetLike(2,2,3));
    //     likeService.createLike(new TweetLike(3,3,4));

    // //     accountService.getAllAccounts().forEach(acc -> System.out.println("print account:"+acc));

//    CommentService commentService = injector.getInstance(CommentService.class);
//    commentService.createComment(new Comment(1,2,1,null,"Nice tweet!",ZonedDateTime.now()));
//    commentService.createComment(new Comment(2,3,1,null,"I agree!",ZonedDateTime.now()));
//    commentService.createComment(new Comment(3,1,2,null,"Interesting point.",ZonedDateTime.now()));
//    commentService.createComment(new Comment(4,2,3,null,"Thanks for sharing.",ZonedDateTime.now()));
//    commentService.createComment(new Comment(5,1,3,null,"Great read!",ZonedDateTime.now()));
//    commentService.createComment(new Comment(6,3,2,null,"Well said.",ZonedDateTime.now()));

        twitterController twitterController = injector.getInstance(twitterController.class);
        twitterController.registerRoutes();

       
    }
}
