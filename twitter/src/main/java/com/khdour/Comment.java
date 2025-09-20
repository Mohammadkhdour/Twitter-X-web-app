package com.khdour;

import java.time.ZonedDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    private int Cid;
    private int Aid;
    private int Tid;
    private Integer parentCid;
    private String content;
    private ZonedDateTime created_at;

}
