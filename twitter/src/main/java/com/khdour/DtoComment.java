package com.khdour;

import java.util.List;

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
