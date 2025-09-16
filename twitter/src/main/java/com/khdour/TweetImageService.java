package com.khdour;

import com.google.inject.Inject;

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
