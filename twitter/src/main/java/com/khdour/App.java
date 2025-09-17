package com.khdour;

import java.time.ZonedDateTime;
import com.google.inject.Guice;
import com.google.inject.Injector;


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

        AccountService accountService = injector.getInstance(AccountService.class);
        // accountService.createAccount(new Account( "user2", "pass1", "user2@example.com", ZonedDateTime.now()));
        // accountService.createAccount(new Account( "user3", "pass2", "user3@example.com", ZonedDateTime.now()));
        // accountService.createAccount(new Account( "user4", "pass3", "user4@example.com", ZonedDateTime.now()));
        
        // TweetService tweetService = injector.getInstance(TweetService.class);
        // tweetService.createTweet(new Tweet(2, 1, "Hello World", ZonedDateTime.now(),null));
        // tweetService.createTweet(new Tweet(3, 2, "Another Tweet", ZonedDateTime.now(),null));
        // tweetService.createTweet(new Tweet(4, 3, "Yet Another Tweet", ZonedDateTime.now(),1));
        // tweetService.createTweet(new Tweet(5, 1, "More Tweets", ZonedDateTime.now(),null));
        // tweetService.createTweet(new Tweet(6, 2, "Tweet Tweet", ZonedDateTime.now(),3));
        // tweetService.createTweet(new Tweet(7, 3, "Last Tweet", ZonedDateTime.now(),null));

        // TweetMedia tweetMedia = new TweetMedia();
        // tweetMedia.setMedia_type(TweetMedia.MediaType.IMAGE);
        // tweetMedia.setMedia_url("http://example.com/image.jpg");
        // tweetMedia.setTid(1);

        // TweetMedia tweetMedia2 = new TweetMedia(2, TweetMedia.MediaType.VIDEO, "http://example.com/video.mp4", 2);

        // TweetMediaService tweetMediaService = injector.getInstance(TweetMediaService.class);
        // tweetMediaService.createTweetMedia(tweetMedia);
        // tweetMediaService.createTweetMedia(tweetMedia2);

        System.out.println(accountService.getAccount(1));
        System.out.println(accountService.getAccountByUsername("user2"));
        accountService.updateAccount(new Account( "user3_updated", "pass3_updated", "user3_updated@example.com", ZonedDateTime.now()));

       // accountService.deleteAccount(2);

        accountService.getAllAccounts().forEach(acc -> System.out.println("print account:"+acc));

        twitterController twitterController = injector.getInstance(twitterController.class);
        twitterController.registerRoutes();

       
    }
}
