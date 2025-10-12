package com.khdour.services;

import com.google.inject.Inject;
import com.khdour.dao.DaoTweetImage;
import com.khdour.models.TweetImage;

public class TweetImageService {
    private DaoTweetImage daoTweetImage;

    @Inject
    public TweetImageService(DaoTweetImage daoTweetImage) {
        this.daoTweetImage = daoTweetImage;
    }

    public int uploadImage(TweetImage image) {
          int generatedId = daoTweetImage.uploadImage(image);
            image.setMid(generatedId);
          return generatedId;
    }

    public TweetImage getImage(int Mid) {
        return daoTweetImage.getImage(Mid);
    }
}
