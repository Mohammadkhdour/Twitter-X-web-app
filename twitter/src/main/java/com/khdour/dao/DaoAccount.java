package com.khdour.dao;

import java.util.List;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.khdour.models.Account;

@RegisterBeanMapper(Account.class)
public interface DaoAccount {
    @SqlUpdate("INSERT INTO Account (username, password, email, bio, userImage_url) VALUES (:username, :password, :email, :bio, :userImage_url)")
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
    void updateAccount( @Bind("aid") int aid, @Bind("username") String username, @Bind("password") String password, @Bind("email") String email);

    @SqlUpdate("UPDATE Account SET username = :username, password = :password, email = :email, bio = :bio, userImage_url = :userImage_url WHERE Aid = :aid")
    void updateAccount( @BindBean Account account);

    @SqlUpdate("DELETE FROM Account WHERE Aid = :Aid")
    void deleteAccount(@Bind("Aid") int Aid);

    @SqlQuery("SELECT * FROM Account WHERE email = :email")
    Account getAccountByEmail(@Bind("email") String email);

    @SqlQuery("SELECT a.* FROM Account a JOIN Tweet t ON a.Aid = t.Aid WHERE t.Tid = :Tid")
    Account getAccountByTweetId(@Bind("Tid") int Tid);

    @SqlUpdate("UPDATE Account SET userImage_url = :userImage_url WHERE Aid = :aid")
    void updateUserImage(@Bind("aid") int aid, @Bind("userImage_url") String userImage_url);
}
