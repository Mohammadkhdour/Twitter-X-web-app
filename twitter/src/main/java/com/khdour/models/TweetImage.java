package com.khdour.models;

import lombok.Data;

@Data
public class TweetImage {
    private int Mid;
    private int Tid;
    private byte [] media;
    private String name;
}
