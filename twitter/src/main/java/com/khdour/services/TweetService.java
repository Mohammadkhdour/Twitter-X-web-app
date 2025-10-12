package com.khdour.services;

import java.util.List;

import com.google.inject.Inject;
import com.khdour.dao.DaoTweet;
import com.khdour.models.Tweet;

public class TweetService {
    private final DaoTweet daoTweet;

    @Inject
    public TweetService(DaoTweet daoTweet) {
        this.daoTweet = daoTweet;
    }

    public void createTweet(Tweet tweet) {
        int generatedId = daoTweet.createTweet(tweet);
        tweet.setTid(generatedId);
    }
    public void updateTweetContent(int Tid, String content) {
        daoTweet.updateTweetContent(Tid, content);
    }

    public String getUsernameById(int Aid) {
        return daoTweet.getUsernamebyID(Aid);
    }

    public void deleteTweet(int Tid) {
        daoTweet.deleteTweet(Tid);
    }
    
    public List<Tweet> getAllTweets() {
        return daoTweet.getAllTweets();
    }

    public List<Tweet> getTweetsByUserId(int Aid) {
        return daoTweet.getTweetsByUserId(Aid);
    }

    public List<Tweet> getTweetsByUsername(String username) {
        return daoTweet.getTweetsByUsername(username);
    }

    public String getUsernameForTweet(int Tid) {
        return daoTweet.getUsernameForTweet(Tid);
    }
    public Tweet getTweetById(int Tid) {
        return daoTweet.getTweetById(Tid);
    }
    public List<Tweet> getTweetsPage(int page) {
        int offset = (page - 1) * 3;
        return daoTweet.get_3_tweet_with_offset(offset);
    }

    public int retweetCount(int Tid) {
        return daoTweet.retweetCount(Tid);
    }

}
