package com.khdour.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TweetMedia {
    private int Mid;
    private MediaType media_type;
    private String media_url;
    private int Tid;

    public enum MediaType {
        IMAGE, VIDEO, AUDIO, FILE
    }
}
