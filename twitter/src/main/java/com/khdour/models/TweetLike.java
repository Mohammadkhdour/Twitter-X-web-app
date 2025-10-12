package com.khdour.models;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TweetLike {
    private int Lid;
    private int Aid;
    private int Tid;
}
