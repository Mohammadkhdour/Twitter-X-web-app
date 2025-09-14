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
        accountService.createAccount(new Account(2, "user2", "pass1", "user2@example.com", ZonedDateTime.now()));
        accountService.createAccount(new Account(3, "user3", "pass2", "user3@example.com", ZonedDateTime.now()));
        accountService.createAccount(new Account(4, "user4", "pass3", "user4@example.com", ZonedDateTime.now()));
        
        TweetService tweetService = injector.getInstance(TweetService.class);
        tweetService.createTweet(new Tweet(2, 1, "Hello World", "2023-10-10"));
        tweetService.createTweet(new Tweet(3, 2, "Another Tweet", "2023-10-11"));
        tweetService.createTweet(new Tweet(4, 3, "Yet Another Tweet", "2023-10-12"));
        tweetService.createTweet(new Tweet(5, 1, "More Tweets", "2023-10-13"));
        tweetService.createTweet(new Tweet(6, 2, "Tweet Tweet", "2023-10-14"));
        tweetService.createTweet(new Tweet(7, 3, "Last Tweet", "2023-10-15"));

        System.out.println(accountService.getAccount(1));
        System.out.println(accountService.getAccountByUsername("user2"));
        accountService.updateAccount(new Account(3, "user3_updated", "pass3_updated", "user3_updated@example.com", ZonedDateTime.now()));

       // accountService.deleteAccount(2);

        accountService.getAllAccounts().forEach(acc -> System.out.println("print account:"+acc));

        twitterController twitterController = injector.getInstance(twitterController.class);
        twitterController.registerRoutes();

       
    }
}
