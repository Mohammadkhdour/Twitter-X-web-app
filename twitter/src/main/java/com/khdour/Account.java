package com.khdour;

import java.time.ZonedDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private int Aid;
    private String username;
    private String password;
    private String email;
    private ZonedDateTime created_at;
}
