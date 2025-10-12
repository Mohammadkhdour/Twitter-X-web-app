package com.khdour.services;

import java.util.List;

import com.google.inject.Inject;
import com.khdour.dao.DaoTweetMedia;
import com.khdour.models.TweetMedia;

public class TweetMediaService {
    private final DaoTweetMedia daoTweetMedia;

    @Inject
    public TweetMediaService(DaoTweetMedia daoTweetMedia) {
        this.daoTweetMedia = daoTweetMedia;
    }

    public void createTweetMedia(TweetMedia tweetMedia) {
        int generatedId = daoTweetMedia.createTweetMedia(tweetMedia);
        tweetMedia.setMid(generatedId);
    }

    public List<TweetMedia> getTweetMediaByTweetId(int tweetId) {
        return daoTweetMedia.getTweetMediaByTweetId(tweetId);
    }

    public void updateTweetMedia(TweetMedia tweetMedia) {
        daoTweetMedia.updateTweetMedia(tweetMedia);
    }

    public void deleteTweetMedia(int Mid) {
        daoTweetMedia.deleteTweetMedia(Mid);
    }

    public TweetMedia getTweetMediaByUrl(String media_url) {
        return daoTweetMedia.getTweetMediaByUrl(media_url);
    }
}
