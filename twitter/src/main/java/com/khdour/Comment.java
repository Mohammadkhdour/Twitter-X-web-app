package com.khdour;

import java.time.ZonedDateTime;

import lombok.Data;

@Data
public class Comment {
    private int Cid;
    private int Aid;
    private int Tid;
    private int parentCid;
    private ZonedDateTime created_at;
    private int numReplies;
    private int numLikes;
    private String content;

}
