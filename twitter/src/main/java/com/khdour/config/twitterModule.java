package com.khdour.config;

import javax.sql.DataSource;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.khdour.dao.DaoAccount;
import com.khdour.dao.DaoComment;
import com.khdour.dao.DaoTweet;
import com.khdour.dao.DaoTweetImage;
import com.khdour.dao.DaoTweetLike;
import com.khdour.dao.DaoTweetMedia;

public class twitterModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(DataSource.class).toInstance(DataSourceConfig.getDataSource("jdbc:mysql://localhost:3306/twitter","root","mohammad1234"));
        bind(Jdbi.class).toInstance(Jdbi.create("jdbc:mysql://localhost:3306/twitter", "root", "mohammad1234").installPlugin(new SqlObjectPlugin()));

    }

    @Singleton
    @Provides
    public DaoAccount provideDaoAccount(Jdbi jdbi) {
        return jdbi.onDemand(DaoAccount.class);
    }

    @Singleton
    @Provides
    public DaoTweet provideDaoTweet(Jdbi jdbi) {
        return jdbi.onDemand(DaoTweet.class);
    }

    @Singleton
    @Provides
    public DaoTweetMedia provideDaoTweetMedia(Jdbi jdbi) {
        return jdbi.onDemand(DaoTweetMedia.class);
    }

    @Singleton
    @Provides
    public DaoTweetImage provideDaoTweetImage(Jdbi jdbi) {
        return jdbi.onDemand(DaoTweetImage.class);
    }

    @Singleton
    @Provides
    public DaoTweetLike provideDaoLike(Jdbi jdbi) {
        return jdbi.onDemand(DaoTweetLike.class);
    }

    @Singleton
    @Provides
    public DaoComment provideDaoComment(Jdbi jdbi){
        return jdbi.onDemand(DaoComment.class);
    }

}
