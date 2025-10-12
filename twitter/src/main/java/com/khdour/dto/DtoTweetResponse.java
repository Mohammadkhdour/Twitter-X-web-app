package com.khdour.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoTweetResponse {
    private boolean isLiked;
    private int likeCount;
    private int commentCount;
    private int retweetCount;

}
