<%-- Java imports --%>
@import java.util.Map
@import edu.cwi.UserAccount

<%-- Parameters --%>
@param String title
@param UserAccount account

@template.jte.accountLayout(
    title = title,
    account = @`@template.jte.userAccount(account.name(), account.formatBalance())`,
    detail = @`@template.jte.transactionsList(account.transactions())`
)

<form action="/logout" method="post">
    <button type="submit">Logout</button>
</form>