package com.khdour;

import java.util.List;

import com.google.inject.Inject;

import io.javalin.Javalin;

public class accountController {
    private final AccountService accountService;

    @Inject
    public accountController(AccountService accountService) {
        this.accountService = accountService;
    }

    public void registerRoutes() {
        Javalin app = Javalin.create().start(7000);
        app.post("/accounts", ctx -> {
            Account account = ctx.bodyAsClass(Account.class);
            accountService.createAccount(account);
            ctx.status(201);
        });

        app.get("/accounts/{Aid}", ctx -> {
            int Aid = Integer.parseInt(ctx.pathParam("Aid"));
            Account account = accountService.getAccount(Aid);
            if (account != null) {
                ctx.json(account);
            } else {
                ctx.status(404);
            }
        });

        app.put("/accounts/{Aid}", ctx -> {
            int Aid = Integer.parseInt(ctx.pathParam("Aid"));
            Account account = ctx.bodyAsClass(Account.class);
            account.setAid(Aid);
            // accountService.updateAccount(account);
            ctx.status(204);
        });

        app.delete("/accounts/{Aid}", ctx -> {
            int Aid = Integer.parseInt(ctx.pathParam("Aid"));
            accountService.deleteAccount(Aid);
            ctx.status(204);
        });

        app.get("/accounts", ctx -> {
            List<Account> accounts = accountService.getAllAccounts();
            ctx.json(accounts);
        });
    }
}
