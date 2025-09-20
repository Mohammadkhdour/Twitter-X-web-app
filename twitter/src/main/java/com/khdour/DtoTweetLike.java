package com.khdour;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoTweetLike {
    private int likeCount;
    private boolean isLiked;
}
