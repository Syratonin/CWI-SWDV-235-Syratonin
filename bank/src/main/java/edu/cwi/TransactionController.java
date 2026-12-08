package edu.cwi;

import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.ibatis.session.SqlSession;

import edu.cwi.data.Account;
import edu.cwi.data.AccountMapper;
import edu.cwi.data.MyBatisConfig;

import java.math.BigDecimal;
import java.util.Map;
import static j2html.TagCreator.*;
import edu.cwi.data.Transaction;
import edu.cwi.data.TransactionMapper;

public class TransactionController implements CrudHandler {

    private final Map<String, String> transactions = new ConcurrentHashMap<>();

    private String htmlString() {
        return html(
                body(
                        h1("Transactions"),

                        form()
                                .withMethod("post")
                                .withAction("/transactions")
                                .with(
                                        input().withName("transaction"),
                                        button("Create Transaction")), // this works

                        each(transactions.entrySet(), transaction -> div(
                                h2("Transaction " + transaction.getKey()),
                                p(transaction.getValue()),

                                form()
                                        .withMethod("put")
                                        .withAction("/transactions/" + transaction.getKey())
                                        .with(
                                                input()
                                                        .withType("text")
                                                        .withName("transaction")
                                                        .withValue(transaction.getValue()),
                                                button("Update Transaction")),

                                form()
                                        .withMethod("delete")
                                        .withAction("/transactions/" + transaction.getKey())
                                        .with(
                                                button("Delete Transaction"))))))
                .render().toString();
    }

    @Override
    public void getAll(Context ctx) {

        ctx.render("jte/accountPage.jte",
                Map.of("transactions", transactions));
    }

    // Use ctx to render all transactions html

    @Override
    public void getOne(Context ctx, String resourceId) {
        // I think it's calling here
        String user = transactions.get(resourceId);

        if (user != null) {
            ctx.html(
                    html(
                            body(
                                    h1("Transaction " + resourceId),
                                    p(user)))
                            .render());

            // Use ctx to render transaction html
        } else {
            ctx.status(404).result("Transaction not found");
        }
    }

    @Override
    public void create(Context ctx) {

        int userId = ctx.cookieStore().get("user-id");

        int accountId = Integer.parseInt(ctx.formParam("accountId"));

        String transactionType = ctx.formParam("transactionType");
        String amount = ctx.formParam("amount");
        String description = ctx.formParam("description");

        if (transactionType == null || transactionType.isBlank()
                || amount == null || amount.isBlank()
                || description == null || description.isBlank()) {

            ctx.status(400).result("Please complete all transaction fields.");
            return;
        }

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            AccountMapper accountMapper = session.getMapper(AccountMapper.class);

            TransactionMapper transactionMapper = session.getMapper(TransactionMapper.class);

            Account account = accountMapper.getById(accountId);

            if (account == null || account.getUserId() != userId) {
                ctx.status(404).result("Account not found");
                return;
            }

            Transaction transaction = new Transaction();

            transaction.setAccountId(accountId);
            transaction.setTransactionType(transactionType);
            transaction.setAmount(new BigDecimal(amount));
            transaction.setDescription(description);

            transactionMapper.insert(transaction);

            session.commit();
        }

        ctx.redirect("/account/" + accountId);
    }

    @Override
    public void update(Context ctx, String resourceId) {

        if (transactions.containsKey(resourceId)) {
            transactions.put(resourceId, ctx.body());

            getAll(ctx);
            // Use ctx to render all transactions html
        } else {
            ctx.status(404).result("Transaction not found");
        }
    }

    @Override
    public void delete(Context ctx, String resourceId) {

        transactions.remove(resourceId);
        ctx.html(htmlString());
        // Use ctx to render all transactions html
    }
}
