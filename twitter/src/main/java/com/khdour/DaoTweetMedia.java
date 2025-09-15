package com.khdour;

import java.util.List;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

@RegisterBeanMapper(TweetMedia.class)
public interface DaoTweetMedia {
    @SqlUpdate("INSERT INTO tweet_media (media_type, media_url, Tid) VALUES (:media_type, :media_url, :Tid)")
    public void createTweetMedia(@BindBean TweetMedia tweetMedia);

    @SqlUpdate("DELETE FROM tweet_media WHERE Mid = :Mid")
    public void deleteTweetMedia(@Bind("Mid") int Mid);

    @SqlQuery("SELECT * FROM tweet_media WHERE Tid = :Tid")
    public List<TweetMedia> getTweetMediaByTweetId(@Bind("Tid") int Tid);

    @SqlUpdate("UPDATE tweet_media SET media_type = :media_type, media_url = :media_url, Tid = :Tid WHERE Mid = :Mid")
    public void updateTweetMedia(@BindBean TweetMedia tweetMedia);
}
