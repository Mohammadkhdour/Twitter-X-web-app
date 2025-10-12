package com.khdour.dao;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.khdour.models.TweetImage;

@RegisterBeanMapper(TweetImage.class)
public interface DaoTweetImage {

    @SqlUpdate("insert into tweetMedia (name, media, Tid) values (:name, :media, :tid)")
    @GetGeneratedKeys("Mid")
   public int uploadImage(@BindBean TweetImage tweetImage);

    @SqlQuery("select media from tweetMedia where Mid = :Mid")
    public TweetImage getImage(@Bind("Mid") int Mid);
}
