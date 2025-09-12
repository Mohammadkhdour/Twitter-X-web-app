package com.khdour;

import lombok.Data;

@Data
public class Tweet {
    private String content;
    private int Tid;
    private int Aid;
    private int Cid;
    private String created_at;
}
