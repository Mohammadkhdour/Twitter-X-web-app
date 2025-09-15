package com.khdour;

import java.util.List;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

@RegisterBeanMapper(Account.class)
public interface DaoAccount {
    @SqlUpdate("INSERT INTO Account (username, password, email) VALUES (:username, :password, :email)")
    @GetGeneratedKeys("Aid")
    int createAccount(@BindBean Account account);

    @SqlQuery("SELECT * FROM Account WHERE Aid = :Aid")
    Account getAccount(@Bind("Aid") int Aid);

    @SqlQuery("SELECT * FROM Account WHERE username = :username")
    Account getAccountByUsername(@Bind("username") String username);

    @SqlQuery("SELECT * FROM Account")
    List<Account> getAllAccounts();

    @SqlQuery("SELECT * FROM Account WHERE username LIKE CONCAT(:username, '%')")
    List<Account> searchAccounts(@Bind("username") String username);

    @SqlUpdate("UPDATE Account SET username = :username, password = :password, email = :email WHERE Aid = :aid")
    void updateAccount(@BindBean Account account);

    @SqlUpdate("DELETE FROM Account WHERE Aid = :Aid")
    void deleteAccount(@Bind("Aid") int Aid);
}
