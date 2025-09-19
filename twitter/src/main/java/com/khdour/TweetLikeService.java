package com.khdour;

import com.google.inject.Inject;

public class TweetLikeService {
    private final DaoTweetLike dtoLike;

    @Inject
    public TweetLikeService(DaoTweetLike dtoLike) {
        this.dtoLike = dtoLike;
    }

    public void createLike(TweetLike like) {
        int generatedId = dtoLike.createLike(like);
        like.setLid(generatedId);
    }
    public void deleteLike(int Lid) {
        dtoLike.deleteLike(Lid);
    }
    public void createLike(int Aid, int Tid) {
        dtoLike.createLike(Aid, Tid);
    }
    
}
