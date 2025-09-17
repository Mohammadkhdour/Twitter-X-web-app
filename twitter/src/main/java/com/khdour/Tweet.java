package com.khdour;

import java.time.Duration;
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
    private Integer reTweetId; // Use Integer to allow null values

    public String getCreatedAtAsString(){
        ZonedDateTime currentTime = ZonedDateTime.now();
        Duration duration = Duration.between(this.created_at, currentTime);
        if (duration.toMinutes() < 1){
            return "Just now";
        } else if (duration.toHours() < 1) {
            return duration.toMinutes() + "m";
        } else if (duration.toDays() < 1) {
            return duration.toHours() + "h";
        } else if (duration.toDays() < 7) {
            return duration.toDays() + "d";
        } else if (duration.toDays() < 30) {
            return duration.toDays()/7 + "w";
        } else if (duration.toDays() < 365) {
            return duration.toDays()/30 + "m";
        } else {
            return duration.toDays()/365 + "y";
        }
    }
}

