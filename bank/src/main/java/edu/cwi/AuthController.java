package edu.cwi;

import io.javalin.http.Context;
import edu.cwi.data.Account;
import edu.cwi.data.AccountMapper;
import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import edu.cwi.data.Transaction;
import edu.cwi.data.TransactionMapper;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.ibatis.session.SqlSession;

public class AuthController {

    record Pair(String a, String b) {
    }

    private static final Map<Pair, UserAccount> userMap = Map.of(
            new Pair("doeJane", "weak"),
            new UserAccount(
                    "7f3a9c21-8b64-4e52-a193-6d2f0c8b5e71",
                    "Jane Doe",
                    AppRole.CUSTOMER,
                    750.00,
                    new ConcurrentHashMap<>(
                            Map.of("1", "Deposited $750.00"))),

            new Pair("doeJohn", "weak"),
            new UserAccount(
                    "2c8e4b76-1d93-4a05-b827-9f6c3e1a5d40",
                    "John Doe",
                    AppRole.CUSTOMER,
                    500.00,
                    new ConcurrentHashMap<>(
                            Map.of("1", "Deposited $500.00"))));

    public static Optional<UserAccount> getUser(String id) {

        Collection<UserAccount> accounts = userMap.values();

        for (UserAccount account : accounts) {
            if (account.id().equals(id)) {
                return Optional.of(account);
            }
        }

        return Optional.empty();
    }

    public static void authenticate(Context ctx) {

        UsersController usersController = new UsersController();

        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        User user = usersController.authenticateUser(ctx, username, password);

        if (user != null) {
            ctx.cookieStore().set("user-id", user.getId());
            ctx.cookieStore().set("user-role", user.getRole());
            ctx.redirect("/accounts");
        } else {
            ctx.cookieStore().clear();
            ctx.redirect("/unauthorized.html");
        }
    }

    public static void renderAccounts(Context ctx) {

        int id = ctx.cookieStore().get("user-id");

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);

            AccountMapper accountMapper = session.getMapper(AccountMapper.class);

            User user = userMapper.getById(id);

            List<Account> accounts = accountMapper.getByUserId(id);

            ctx.render("jte/accountsPage.jte", Map.of(
                    "title", "My Accounts",
                    "user", user,
                    "accounts", accounts));
        }
    }

    public static void renderAccountDetail(Context ctx) {

        int id = ctx.cookieStore().get("user-id");

        String accountId = ctx.pathParam("id");

        int accountNumber = Integer.parseInt(accountId);

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);

            AccountMapper accountMapper = session.getMapper(AccountMapper.class);

            TransactionMapper transactionMapper = session.getMapper(TransactionMapper.class);

            User user = userMapper.getById(id);

            Account account = accountMapper.getById(accountNumber);

            if (account == null || account.getUserId() != id) {
                ctx.status(404).result("Account not found");
                return;
            }

            List<Transaction> transactions = transactionMapper.getByAccountId(accountNumber);

            // Display the account detail page
            ctx.render("jte/accountDetailPage.jte", Map.of(
                    "title", "Account Details",
                    "user", user,
                    "account", account,
                    "transactions", transactions));
        }
    }

    public static void logout(Context ctx) {
        ctx.cookieStore().clear();
        ctx.redirect("/");
    }
}
