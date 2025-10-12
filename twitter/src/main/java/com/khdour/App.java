package com.khdour;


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

        twitterController twitterController = injector.getInstance(twitterController.class);
        twitterController.registerRoutes();

       
    }
}
