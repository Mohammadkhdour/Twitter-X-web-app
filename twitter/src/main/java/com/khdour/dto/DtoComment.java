package com.khdour.dto;

import java.util.List;

import com.khdour.models.Account;
import com.khdour.models.Comment;
import com.khdour.models.TweetMedia;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoComment {
    private Comment comment;
    private Account account;
    private List<TweetMedia> medias;
    private List<DtoComment> replies;
    private DtoTweetResponse commentResponse;

    
}
