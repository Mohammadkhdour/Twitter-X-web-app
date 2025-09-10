package com.khdour;

import java.time.ZonedDateTime;
import lombok.Data;

@Data
public class Account {
    private String username;
    private String password;
    private String email;
    private String id;
    private ZonedDateTime created_at;
}
