package com.khdour.dto;

import java.util.List;

import com.khdour.models.Account;
import com.khdour.models.Tweet;
import com.khdour.models.TweetMedia;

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
