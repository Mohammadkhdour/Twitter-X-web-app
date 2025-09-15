package com.khdour;


import java.time.ZonedDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tweet {
    private int Tid;
    private int Aid;
    private String content;
    private ZonedDateTime created_at;

}
