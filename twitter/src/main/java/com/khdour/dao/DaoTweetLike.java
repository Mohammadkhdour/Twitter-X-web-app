package com.khdour.dao;

import java.util.List;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.khdour.models.TweetLike;

@RegisterBeanMapper(TweetLike.class)
public interface DaoTweetLike {

    @SqlUpdate("INSERT INTO tweet_likes (Aid, Tid) VALUES (:aid, :tid)")
    @GetGeneratedKeys("Lid")
    public int createLike(@BindBean TweetLike like);

    @SqlUpdate("DELETE FROM tweet_likes WHERE Lid = :lid")
    public void deleteLike(@Bind("lid") int lid);

    @SqlUpdate("DELETE FROM tweet_likes WHERE Aid = :aid AND Tid = :tid")
    public void deleteLike(@Bind("aid") int Aid, @Bind("tid") int Tid);

    @SqlUpdate("INSERT INTO tweet_likes (Aid, Tid) VALUES (:aid, :tid)")
    @GetGeneratedKeys("Lid")
    public int createLike(@Bind("aid") int aid, @Bind("tid") int tid);

    @SqlQuery("SELECT Aid FROM tweet_likes WHERE Tid = :tid")
    public List<Integer> getLikesByTweetId(@Bind("tid") int tid);

    @SqlQuery("SELECT COUNT(*) > 0 FROM tweet_likes WHERE Aid = :aid AND Tid = :tid")
    public boolean hasUserLikedTweet(@Bind("aid") int aid, @Bind("tid") int tid);

    @SqlQuery("SELECT COUNT(*) FROM tweet_likes WHERE Tid = :tid")
    public int likeCount(@Bind("tid") int tid);

}
