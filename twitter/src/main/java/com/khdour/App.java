package com.khdour;


import com.google.inject.Guice;
import com.google.inject.Injector;
import com.khdour.config.flywayMigration;
import com.khdour.config.twitterModule;
import com.khdour.controllers.twitterRoutes;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;


/**
 * Hello world!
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

        twitterRoutes twitterController = injector.getInstance(twitterRoutes.class);
        twitterController.registerRoutes(app);

        app.start(8080);


       
    }
}
