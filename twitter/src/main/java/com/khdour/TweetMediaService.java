package com.khdour;

import java.util.List;

import com.google.inject.Inject;

public class TweetMediaService {
    private final DaoTweetMedia daoTweetMedia;

    @Inject
    public TweetMediaService(DaoTweetMedia daoTweetMedia) {
        this.daoTweetMedia = daoTweetMedia;
    }

    public void createTweetMedia(TweetMedia tweetMedia) {
        daoTweetMedia.createTweetMedia(tweetMedia);
    }

    public List<TweetMedia> getTweetMedia(int Mid) {
        return daoTweetMedia.getTweetMediaByTweetId(Mid);
    }

    public void updateTweetMedia(TweetMedia tweetMedia) {
        daoTweetMedia.updateTweetMedia(tweetMedia);
    }

    public void deleteTweetMedia(int Mid) {
        daoTweetMedia.deleteTweetMedia(Mid);
    }
}
