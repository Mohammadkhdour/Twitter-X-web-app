package com.khdour;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

public interface DaoAccount {
    @SqlUpdate("INSERT INTO Account (username, password, email) VALUES (:username, :password, :email)")
    void createAccount(Account account);

    @SqlQuery("SELECT * FROM Account WHERE Aid = :Aid")
    Account getAccount(int Aid);

    @SqlUpdate("UPDATE Account SET username = :username, password = :password, email = :email WHERE Aid = :Aid")
    void updateAccount(Account account);

    @SqlUpdate("DELETE FROM Account WHERE Aid = :Aid")
    void deleteAccount(int Aid);
}
