package com.khdour;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

@RegisterBeanMapper(TweetLike.class)
public interface DaoTweetLike {

    @SqlUpdate("INSERT INTO tweet_likes (Aid, Tid) VALUES (:aid, :tid)")
    @GetGeneratedKeys("Lid")
    public int createLike(@BindBean TweetLike like);

    @SqlUpdate("DELETE FROM tweet_likes WHERE Lid = :lid")
    public void deleteLike(int lid);

    @SqlUpdate("INSERT INTO tweet_likes (Aid, Tid) VALUES (:aid, :tid)")
    @GetGeneratedKeys("Lid")
    public int createLike(int aid, int tid);

}
