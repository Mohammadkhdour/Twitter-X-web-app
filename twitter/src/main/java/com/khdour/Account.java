package com.khdour;

import java.time.ZonedDateTime;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Account {
    private int Aid;
    private String username;
    private String password;
    private String email;
    private ZonedDateTime created_at;

    public Account(String username, String password, String email, ZonedDateTime created_at) {
      this.username = username;
      this.password = password;
      this.email = email;
      this.created_at = created_at;
   }

}

