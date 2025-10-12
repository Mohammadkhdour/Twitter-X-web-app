package com.khdour.dao;

import java.util.List;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.khdour.models.Tweet;
@RegisterBeanMapper(Tweet.class)
public interface DaoTweet {
    @SqlUpdate("INSERT INTO Tweet (content, Aid, created_at, reTweetId) VALUES (:content, :aid, :created_at, :reTweetId)")
    @GetGeneratedKeys("Tid")
    public int createTweet(@BindBean Tweet tweet);

    @SqlQuery("SELECT a.username FROM Account a WHERE a.Aid = :Aid")
    public String getUsernamebyID(@Bind("Aid") int Aid);

    @SqlUpdate("UPDATE Tweet SET content = :content WHERE Tid = :Tid")
    public void updateTweetContent(@Bind("Tid") int Tid, @Bind("content") String content);

    @SqlUpdate("DELETE FROM Tweet WHERE Tid = :Tid")
    public void deleteTweet(@Bind("Tid") int Tid);

    @SqlQuery("SELECT * FROM Tweet WHERE Aid = :Aid order by created_at desc")
    public List<Tweet> getTweetsByUserId(@Bind("Aid") int Aid);

    @SqlQuery("SELECT t.* FROM Tweet t JOIN Account a ON t.Aid = a.Aid WHERE a.username = :username order by t.created_at desc")
    public List<Tweet> getTweetsByUsername(@Bind("username") String username);

    @SqlQuery("SELECT * FROM Tweet order by created_at desc")
    public List<Tweet> getAllTweets();

    @SqlQuery("SELECT * FROM Tweet order by created_at desc LIMIT 3 OFFSET :offset")
    public List<Tweet> get_3_tweet_with_offset(@Bind("offset") int offset);

    @SqlQuery("SELECT a.username FROM Account a JOIN Tweet t ON a.Aid = t.Aid WHERE t.Tid = :Tid")
    public String getUsernameForTweet(@Bind("Tid") int Tid);

    @SqlQuery("SELECT * FROM Tweet WHERE Tid = :Tid")
    public Tweet getTweetById(@Bind("Tid") int Tid);

    @SqlQuery("SELECT COUNT(*) FROM Tweet WHERE reTweetId = :Tid")
    public int retweetCount(@Bind("Tid") int Tid);
    

}