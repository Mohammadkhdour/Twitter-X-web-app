package com.khdour.services;

import java.util.List;

import com.google.inject.Inject;
import com.khdour.dao.DaoAccount;
import com.khdour.models.Account;

public class AccountService {
    private final DaoAccount daoAccount;

    @Inject
    public AccountService(DaoAccount daoAccount) {
        this.daoAccount = daoAccount;
    }
    public void createAccount(Account account) {
       int generatedId = daoAccount.createAccount(account);
       account.setAid(generatedId);
    }
    public Account getAccount(int Aid) {
        return daoAccount.getAccount(Aid);
    }
    public Account getAccountByUsername(String username) {
        return daoAccount.getAccountByUsername(username);
    }
    public void updateAccount(int Aid, String username, String password, String email) {
         daoAccount.updateAccount(Aid, username, password, email);
    }

    public void updateAccount(Account account) {
        daoAccount.updateAccount(account);
    }


    public void deleteAccount(int Aid) {
        daoAccount.deleteAccount(Aid);
    }
    public List<Account> getAllAccounts() {
        return daoAccount.getAllAccounts();
    }

    public List<Account> searchAccounts(String username) {
        return daoAccount.searchAccounts(username);
    }

    public Account getAccountByEmail(String email) {
        return daoAccount.getAccountByEmail(email);
    }

    public Account getAccountByTweetId(int Tid) {
        return daoAccount.getAccountByTweetId(Tid);
    }

    public void updateUserImage(int Aid, String userImage_url) {
        daoAccount.updateUserImage(Aid, userImage_url);
    }
}
