package com.khdour;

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
    public void seeTweetMedia(){
        System.out.println("Media Type: " + media_type);
        System.out.println("Media URL: " + media_url);
        System.out.println("Tweet ID: " + Tid);
    }
}
