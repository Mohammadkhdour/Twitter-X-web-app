package com.khdour;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DtoTweet {
    private Tweet tweet;
    private List<TweetMedia> medias;
    private Account account;
    private DtoTweet reTweeted;
    private DtoTweetResponse tweetResponse;
    private Account currentUser;
}
