package com.khdour.dao;

import java.util.List;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.khdour.models.TweetMedia;

@RegisterBeanMapper(TweetMedia.class)
public interface DaoTweetMedia {
    @SqlUpdate("INSERT INTO tweet_media (media_type, media_url, Tid) VALUES (:media_type, :media_url, :tid)")
    @GetGeneratedKeys("Mid")
    public int createTweetMedia(@BindBean TweetMedia tweetMedia);

    @SqlUpdate("DELETE FROM tweet_media WHERE Mid = :mid")
    public void deleteTweetMedia(@Bind("mid") int mid);

    @SqlQuery("SELECT * FROM tweet_media WHERE Tid = :tid")
    public List<TweetMedia> getTweetMediaByTweetId(@Bind("tid") int tid);

    @SqlUpdate("UPDATE tweet_media SET media_type = :media_type, media_url = :media_url, Tid = :tid WHERE Mid = :mid")
    public void updateTweetMedia(@BindBean TweetMedia tweetMedia);

    @SqlQuery("SELECT * FROM tweet_media WHERE media_url = :media_url")
    public TweetMedia getTweetMediaByUrl(@Bind("media_url") String media_url);

    
}
