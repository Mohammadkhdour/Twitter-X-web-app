package com.khdour.services;

import java.util.List;

import com.google.inject.Inject;
import com.khdour.dao.DaoTweetLike;
import com.khdour.models.TweetLike;

public class TweetLikeService {
    private final DaoTweetLike daoLike;

    @Inject
    public TweetLikeService(DaoTweetLike daoLike) {
        this.daoLike = daoLike;
    }

    public void createLike(TweetLike like) {
        int generatedId = daoLike.createLike(like);
        like.setLid(generatedId);
    }
    public void deleteLike(int Lid) {
        daoLike.deleteLike(Lid);
    }

    public void deleteLike(int Aid, int Tid) {
        daoLike.deleteLike(Aid, Tid);
    }

    public void createLike(int Aid, int Tid) {
        int generatedId = daoLike.createLike(Aid, Tid);
        TweetLike like = new TweetLike();
        like.setLid(generatedId);
        like.setAid(Aid);
        like.setTid(Tid);
    }

    public List<Integer> getLikesByTweetId(int Tid) {
        return daoLike.getLikesByTweetId(Tid);
    }

    public boolean hasUserLikedTweet(int Aid, int Tid) {
        return daoLike.hasUserLikedTweet(Aid, Tid);
    }
    public int likeCount(int Tid) {
        return daoLike.likeCount(Tid);
    }
    
}
