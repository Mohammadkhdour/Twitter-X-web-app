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
        accountService.createAccount(new Account(1, "user1", "pass1", "user1@example.com", ZonedDateTime.now()));
        accountService.createAccount(new Account(2, "user2", "pass2", "user2@example.com", ZonedDateTime.now()));
        accountService.createAccount(new Account(3, "user3", "pass3", "user3@example.com", ZonedDateTime.now()));

        System.out.println(accountService.getAccount(1));
        System.out.println(accountService.getAccountByUsername("user2"));
        accountService.updateAccount(new Account(3, "user3_updated", "pass3_updated", "user3_updated@example.com", ZonedDateTime.now()));

        accountService.deleteAccount(2);

        accountService.getAllAccounts().forEach(acc -> System.out.println("print account:"+acc));

        twitterController twitterController = injector.getInstance(twitterController.class);
        twitterController.registerRoutes();

       
    }
}
