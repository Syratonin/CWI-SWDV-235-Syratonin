@import edu.cwi.data.User
@import edu.cwi.data.Account
@import java.util.List

@param String title
@param User user
@param List<Account> accounts


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${title}</title>
</head>
<body>

    <h1>Welcome, ${user.getFirstName()}!</h1>

    <h2>Accounts</h2>

    @for(Account account : accounts)
        <div>
            <p>Account ID: ${account.getId()}</p>
 
                <p>
                    <strong>Account Type:</strong>
                    ${account.getAccountType()}
                </p>

                <p>
                    <strong>Balance:</strong>
                    $${account.getBalance()}
                </p>

                <a
                    href="/account/${account.getId()}"
                >
                    View Account Details
                </a>

            </div>

    @endfor

        <form action="/logout" method="post">
            <button type="submit">
                Log Out
            </button>
        </form>

</body>
</html>
