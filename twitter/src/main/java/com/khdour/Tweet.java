package com.khdour;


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
    private String created_at;

}
