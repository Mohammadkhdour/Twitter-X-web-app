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
    private static int numOfAccounts = 0;

    public Account(String username, String password, String email, ZonedDateTime created_at) {
      this.Aid = ++numOfAccounts;
      this.username = username;
      this.password = password;
      this.email = email;
      this.created_at = created_at;
   }

   public static int getNumOfAccounts() {
      return numOfAccounts;
   }
}

